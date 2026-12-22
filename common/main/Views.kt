package dev.doom2615.equicord

import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.LruCache
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import com.discord.utilities.lifecycle.ActivityProvider
import com.discord.widgets.user.usersheet.WidgetUserSheet
import dev.mantikafasi.manticord.plugins.api.PluginChannelContext
import dev.mantikafasi.manticord.plugins.api.PluginProfileContext
import dev.mantikafasi.manticord.plugins.api.pluginProfileContribution
import dev.mantikafasi.manticord.plugins.api.PluginComposerContext
import dev.mantikafasi.manticord.plugins.api.PluginComposerZone
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.PluginSlashCommandBuilder
import dev.mantikafasi.manticord.plugins.api.PluginSlashCommandContext
import dev.mantikafasi.manticord.plugins.api.pluginComposerContribution
import dev.mantikafasi.manticord.plugins.api.pluginHeaderContribution
import dev.mantikafasi.manticord.plugins.api.pluginAsyncSlashCommand
import dev.mantikafasi.manticord.plugins.api.pluginSlashCommand
import java.io.File
import java.util.concurrent.Executors

private fun iconText(context: Context) = TextView(context).apply {
    gravity = Gravity.CENTER
    textSize = 18f
    minWidth = context.px(40)
    minHeight = context.px(40)
}

/** A button in the channel header showing [icon]. */
fun PluginScope.headerButton(
    id: String,
    title: String,
    icon: (PluginChannelContext) -> String,
    visible: (PluginChannelContext) -> Boolean = { true },
    onClick: (PluginChannelContext) -> Unit,
) {
    ui.registerHeader(pluginHeaderContribution(id, title, ::iconText) {
        bind = { view, channel ->
            (view as TextView).text = icon(channel)
            view.contentDescription = title
        }
        this.onClick = { guard { onClick(it) } }
        isVisible = visible
    })
}

/** A button in the message box showing [icon]. */
fun PluginScope.composerButton(
    id: String,
    title: String,
    icon: String,
    zone: PluginComposerZone = PluginComposerZone.INSIDE_END,
    onClick: (PluginComposerContext) -> Unit,
) {
    ui.registerComposer(pluginComposerContribution(id, zone, ::iconText) {
        this.title = title
        bind = { view, composer ->
            (view as TextView).text = icon
            view.contentDescription = title
            view.setOnClickListener { guard { onClick(composer) } }
        }
    })
}

/** A slash command that sends the text [run] returns. */
fun PluginScope.command(
    name: String,
    description: String,
    options: PluginSlashCommandBuilder.() -> Unit = {},
    run: (PluginSlashCommandContext) -> String,
) {
    ui.registerSlashCommand(pluginSlashCommand(name, name, description, run, options))
}

/** A slash command that sends nothing itself. */
fun PluginScope.action(
    name: String,
    description: String,
    options: PluginSlashCommandBuilder.() -> Unit = {},
    run: (PluginSlashCommandContext) -> Unit,
) {
    ui.registerSlashCommand(pluginAsyncSlashCommand(name, name, description, { context, respond ->
        respond(null)
        guard { run(context) }
    }, options))
}

fun PluginSlashCommandContext.text(name: String): String = arguments[name]?.toString().orEmpty()

/** One line of a [listPage]. */
class Entry(val text: String, val onClick: ((Context) -> Unit)? = null)

private const val MAX_ENTRIES = 300

/** A page of tappable lines with a search box. */
fun PluginScope.listPage(title: String, subtitle: String = "", entries: List<Entry>) = dialogs.page(title, subtitle) { context ->
    val lines = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
    fun show(query: String) {
        lines.removeAllViews()
        // shortcut: only the first 300 matches are listed, use a RecyclerView if people need to scroll further
        val matches = entries.filter { it.text.contains(query, ignoreCase = true) }.take(MAX_ENTRIES)
        matches.forEach { entry ->
            lines.addView(TextView(context).apply {
                text = entry.text
                textSize = 16f
                setPadding(context.px(16), context.px(12), context.px(16), context.px(12))
                if (entry.onClick != null) setOnClickListener { guard { entry.onClick.invoke(context) } }
                else setTextIsSelectable(true)
            })
        }
        if (matches.isEmpty()) lines.addView(TextView(context).apply {
            text = "Nothing here"
            setPadding(context.px(16), context.px(12), context.px(16), context.px(12))
        })
    }
    show("")
    LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
        if (entries.size > 8) addView(EditText(context).apply {
            hint = "Search"
            onText { show(it) }
        })
        addView(ScrollView(context).apply { addView(lines) })
    }
}

fun TextView.onText(block: (String) -> Unit) = addTextChangedListener(object : TextWatcher {
    override fun afterTextChanged(text: Editable) = guard { block(text.toString()) }
    override fun beforeTextChanged(text: CharSequence?, start: Int, count: Int, after: Int) = Unit
    override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) = Unit
})

/** Asks for text on a page and passes it on when saved. */
fun PluginScope.askText(title: String, hint: String, initial: String = "", onSave: (String) -> Unit) =
    dialogs.page(title, hint) { context ->
        val input = EditText(context).apply {
            this.hint = hint
            setText(initial)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE
        }
        LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(context.px(16), context.px(16), context.px(16), context.px(16))
            addView(input)
            addView(Button(context).apply {
                text = "Save"
                setOnClickListener {
                    guard { onSave(input.text.toString()) }
                    context.closePage()
                }
            })
        }
    }

/** A page showing one picture. */
fun PluginScope.imagePage(title: String, url: String) = dialogs.page(title) { context ->
    ImageView(context).apply {
        adjustViewBounds = true
        scaleType = ImageView.ScaleType.FIT_CENTER
        loadImage(url) { setImageBitmap(it) }
    }
}

fun Context.closePage() {
    var current: Context? = this
    while (current is ContextWrapper && current !is Activity) current = current.baseContext
    @Suppress("DEPRECATION")
    (current as? Activity)?.onBackPressed()
}

/** Sets the text only when it changed, so doing it before every frame does not lay out again. */
fun TextView.show(value: CharSequence) {
    if (text.toString() != value.toString()) text = value
}

/** Adds [mark] after the view's text, once. */
fun TextView.addMark(mark: String) {
    if (mark.isNotEmpty() && !text.endsWith(mark)) append(mark)
}

fun View.eachView(block: (View) -> Unit) {
    block(this)
    if (this is ViewGroup) for (index in 0 until childCount) getChildAt(index).eachView(block)
}

private val images = object : LruCache<String, Bitmap>(24 * 1024 * 1024) {
    override fun sizeOf(key: String, value: Bitmap) = value.byteCount
}
private val failed = java.util.Collections.synchronizedSet(HashSet<String>())
private val waiting = HashMap<String, MutableList<(Bitmap) -> Unit>>()
private val loader = Executors.newFixedThreadPool(3)

/** Decodes [bytes] to at most about [side] pixels a side. */
fun decodeImage(bytes: ByteArray, side: Int = 1024): Bitmap {
    val size = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, size)
    val options = BitmapFactory.Options().apply {
        inSampleSize = 1
        while (maxOf(size.outWidth, size.outHeight) / (inSampleSize * 2) >= side) inSampleSize *= 2
    }
    return checkNotNull(BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)) { "Not an image" }
}

fun cachedImage(url: String): Bitmap? = images.get(url)

/** Loads a picture once and hands it over on the main thread; one that failed is not tried again. */
fun loadImage(url: String, done: (Bitmap) -> Unit) {
    images.get(url)?.let { return onMain { done(it) } }
    if (url in failed) return
    synchronized(waiting) {
        waiting[url]?.let { it.add(done); return }
        waiting[url] = mutableListOf(done)
    }
    loader.execute {
        val image = runCatching { decodeImage(download(url, 16 * 1024 * 1024)) }.getOrNull()
        if (image == null) failed.add(url) else images.put(url, image)
        val calls = synchronized(waiting) { waiting.remove(url).orEmpty() }
        if (image != null) onMain { calls.forEach { it(image) } }
    }
}

/** Saves a file to Downloads. */
fun Context.saveFile(name: String, type: String, bytes: ByteArray) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
        File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), name).writeBytes(bytes)
        return
    }
    val values = ContentValues().apply {
        put(MediaStore.MediaColumns.DISPLAY_NAME, name)
        put(MediaStore.MediaColumns.MIME_TYPE, type)
    }
    val uri = checkNotNull(contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values))
    checkNotNull(contentResolver.openOutputStream(uri)).use { it.write(bytes) }
}

fun safeName(name: String) = name.replace(Regex("[^\\p{L}\\p{N}._ -]"), "_").trim().ifEmpty { "file" }

/** Opens someone's profile sheet over whatever is on screen. */
fun PluginScope.openUser(userId: Long, guildId: Long? = null) = runOnMainThread {
    val link = "https://discord.com/users/$userId"
    val activity = ActivityProvider.getActivity()
    if (activity is FragmentActivity) {
        WidgetUserSheet.Companion.show(activity.supportFragmentManager, userId, guildId = guildId)
    } else {
        it.openUrl(link)
    }
}

/** A profile section with one picture, shown when [url] is not null. */
fun PluginScope.profileImage(id: String, title: String, url: (PluginProfileContext) -> String?) {
    ui.registerProfile(pluginProfileContribution(id, title, { context ->
        ImageView(context).apply {
            adjustViewBounds = true
            contentDescription = title
        }
    }) {
        isVisible = { url(it) != null }
        bind = { view, profile ->
            val link = url(profile)
            view.tag = link
            (view as ImageView).setImageDrawable(null)
            if (link != null) loadImage(link) { if (view.tag == link) view.setImageBitmap(it) }
        }
    })
}
