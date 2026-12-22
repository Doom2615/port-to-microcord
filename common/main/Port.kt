package dev.doom2615.equicord

import android.app.Activity
import android.app.Application
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory
import androidx.recyclerview.widget.RecyclerView
import com.discord.models.message.Message
import com.discord.utilities.lifecycle.ActivityProvider
import com.discord.utilities.mg_recycler.MGRecyclerAdapter
import com.discord.widgets.channels.memberlist.adapter.ChannelMembersListAdapter
import com.discord.widgets.chat.list.adapter.WidgetChatListAdapter
import com.discord.widgets.chat.list.entries.AttachmentEntry
import com.discord.widgets.chat.list.entries.EmbedEntry
import com.discord.widgets.chat.list.entries.MediaMosaicEntry
import com.discord.widgets.chat.list.entries.MessageEntry
import com.discord.widgets.chat.list.entries.ReactionsEntry
import com.discord.widgets.chat.list.entries.StickerEntry
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.util.WeakHashMap
import rx.Completable
import rx.Observable

/** A plugin whose subscriptions, timers and view hooks end when it is turned off. */
abstract class Port : ManticordPlugin {
    private val cleanup = mutableListOf<() -> Unit>()
    private val main by lazy { Handler(Looper.getMainLooper()) }
    private val hidden = WeakHashMap<View, Int>()
    private val blanked = WeakHashMap<View, Boolean>()

    protected abstract fun PluginScope.load()

    final override fun start(scope: PluginScope): Completable = Completable.fromAction {
        try {
            scope.load()
        } catch (error: Throwable) {
            end()
            throw error
        }
    }

    final override fun stop(): Completable = Completable.fromAction(::end)

    private fun end() {
        val steps = synchronized(cleanup) { cleanup.toList().also { cleanup.clear() } }
        steps.forEach { guard(it) }
    }

    fun onStop(step: () -> Unit) {
        synchronized(cleanup) { cleanup.add(step) }
    }

    fun <T> Observable<T>.each(block: (T) -> Unit) {
        val subscription = subscribe({ value -> guard { block(value) } }, { Log.w(TAG, "Subscription ended", it) })
        onStop { subscription.unsubscribe() }
    }

    /** Runs [block] on the main thread every [ms]. */
    fun every(ms: Long, block: () -> Unit) {
        val task = object : Runnable {
            override fun run() {
                guard(block)
                main.postDelayed(this, ms)
            }
        }
        main.postDelayed(task, ms)
        onStop { main.removeCallbacks(task) }
    }

    fun later(ms: Long, block: () -> Unit) {
        val task = Runnable { guard(block) }
        main.postDelayed(task, ms)
        onStop { main.removeCallbacks(task) }
    }

    /** Calls [attach] with every activity as it comes to the front, the current one included. */
    fun PluginScope.onActivity(attach: (Activity) -> Unit) {
        val application = applicationContext.applicationContext as? Application ?: return
        val callbacks = object : Application.ActivityLifecycleCallbacks {
            override fun onActivityResumed(activity: Activity) = guard { attach(activity) }
            override fun onActivityCreated(activity: Activity, state: Bundle?) = Unit
            override fun onActivityStarted(activity: Activity) = Unit
            override fun onActivityPaused(activity: Activity) = Unit
            override fun onActivityStopped(activity: Activity) = Unit
            override fun onActivitySaveInstanceState(activity: Activity, state: Bundle) = Unit
            override fun onActivityDestroyed(activity: Activity) = Unit
        }
        application.registerActivityLifecycleCallbacks(callbacks)
        onStop { application.unregisterActivityLifecycleCallbacks(callbacks) }
        runOnMainThread { guard { ActivityProvider.getActivity()?.let(attach) } }
    }

    /** Calls [draw] with the window's root view before each frame, so it must be cheap and repeatable. */
    fun PluginScope.beforeFrame(draw: (View) -> Unit) {
        val listeners = WeakHashMap<View, ViewTreeObserver.OnPreDrawListener>()
        onActivity { activity ->
            val root = activity.window.decorView
            if (root in listeners) return@onActivity
            val listener = ViewTreeObserver.OnPreDrawListener { guard { draw(root) }; true }
            root.viewTreeObserver.addOnPreDrawListener(listener)
            listeners[root] = listener
        }
        onStop {
            main.post {
                listeners.forEach { (root, it) -> root.viewTreeObserver.removeOnPreDrawListener(it) }
                hidden.keys.toList().forEach { it.hide(false) }
                blanked.keys.toList().forEach { it.blank(false) }
                painted.toList().forEach { it.foreground = null }
            }
        }
    }

    /** Draws a moving picture over every screen, without taking touches. */
    fun PluginScope.overlay(create: () -> Animation) {
        val shown = WeakHashMap<View, Animation>()
        beforeFrame { root ->
            val animation = shown.getOrPut(root) { create().also(root.overlay::add) }
            animation.setBounds(0, 0, root.width, root.height)
        }
        onActivity { activity ->
            val root = activity.window.decorView
            if (root in shown) return@onActivity
            every(33) { if (root.isAttachedToWindow && root.hasWindowFocus()) root.invalidate() }
        }
        onStop { main.post { shown.forEach { (root, it) -> root.overlay.remove(it) } } }
    }

    /**
     * Calls [bind] with each visible row of the list called [list] and the item it shows, before each
     * frame: rows are reused, so it must also undo what it did for another item. [onTap] returns true
     * to keep a tap from the row.
     */
    fun PluginScope.rows(list: String, onTap: ((View, Any) -> Boolean)? = null, bind: (View, Any) -> Unit) {
        val taps = WeakHashMap<RecyclerView, RecyclerView.OnItemTouchListener>()
        var searched = 0L
        val found = WeakHashMap<View, RecyclerView>()
        beforeFrame { root ->
            var recycler = found[root]?.takeIf { it.isAttachedToWindow }
            if (recycler == null) {
                val now = System.currentTimeMillis()
                if (now - searched < 250) return@beforeFrame
                searched = now
                recycler = findList(root, list) ?: return@beforeFrame
                found[root] = recycler
            }
            if (onTap != null && recycler !in taps) {
                taps[recycler] = tapListener(recycler, onTap).also(recycler::addOnItemTouchListener)
            }
            for (index in 0 until recycler.childCount) {
                val row = recycler.getChildAt(index)
                val item = rowItem(recycler.adapter, recycler.getChildAdapterPosition(row)) ?: continue
                guard { bind(row, item) }
            }
        }
        onStop {
            main.post {
                taps.forEach { (recycler, listener) -> recycler.removeOnItemTouchListener(listener) }
                found.values.forEach { it.adapter?.notifyDataSetChanged() }
            }
        }
    }

    private fun tapListener(recycler: RecyclerView, onTap: (View, Any) -> Boolean): RecyclerView.OnItemTouchListener {
        val detector = GestureDetector(recycler.context, object : GestureDetector.SimpleOnGestureListener() {
            override fun onSingleTapUp(event: MotionEvent): Boolean {
                val row = recycler.findChildViewUnder(event.x, event.y) ?: return false
                val item = rowItem(recycler.adapter, recycler.getChildAdapterPosition(row)) ?: return false
                return onTap(row, item)
            }
        })
        return object : RecyclerView.SimpleOnItemTouchListener() {
            override fun onInterceptTouchEvent(view: RecyclerView, event: MotionEvent) = detector.onTouchEvent(event)
        }
    }

    /** Takes a row out of its list, or puts it back. */
    fun View.hide(hide: Boolean) {
        val params = layoutParams ?: return
        if (hide && this !in hidden) {
            hidden[this] = params.height
            params.height = 0
            visibility = View.GONE
            layoutParams = params
        } else if (!hide) {
            val height = hidden.remove(this) ?: return
            params.height = height
            visibility = View.VISIBLE
            layoutParams = params
        }
    }

    /** Makes a view invisible in its place, or visible again. */
    fun View.blank(blank: Boolean) {
        if (blank) blanked[this] = true else if (blanked.remove(this) == null) return
        alpha = if (blank) 0f else 1f
    }

    protected companion object {
        const val TAG = "EquicordPorts"
    }
}

abstract class Animation : ColorDrawable(0)

inline fun guard(block: () -> Unit) {
    try {
        block()
    } catch (error: Throwable) {
        Log.w("EquicordPorts", "A port failed", error)
    }
}

/** The member list has no name of its own, so it is found by what it shows. */
const val MEMBERS = "members"

private fun findList(view: View, name: String): RecyclerView? {
    if (name != MEMBERS) return view.child(name) as? RecyclerView
    if (view is RecyclerView && view.adapter is ChannelMembersListAdapter) return view
    if (view is ViewGroup) for (index in 0 until view.childCount) findList(view.getChildAt(index), name)?.let { return it }
    return null
}

/** The first view with the host's resource name [id] below this one. */
fun View.child(id: String): View? {
    val number = ids.getOrPut(id) { resources.getIdentifier(id, "id", context.packageName) }
    return if (number == 0) null else findViewById(number)
}

private val ids = java.util.concurrent.ConcurrentHashMap<String, Int>()

/** The item behind a row. The server and member lists keep theirs in a private field. */
internal fun rowItem(adapter: Any?, position: Int): Any? {
    if (adapter == null || position < 0) return null
    if (adapter is WidgetChatListAdapter) return adapter.data.list.getOrNull(position)
    if (adapter is MGRecyclerAdapter<*>) return adapter.getItem(position)
    val field = adapter.javaClass.declaredFields.firstOrNull { it.name == "items" || it.name == "memberList" } ?: return null
    field.isAccessible = true
    val items = field.get(adapter) ?: return null
    if (items is List<*>) return items.getOrNull(position)
    val get = items.javaClass.methods.first { it.name == "get" && it.parameterTypes.size == 1 }
    get.isAccessible = true
    return get.invoke(items, position)
}

/** The message a chat row belongs to, whatever part of it the row shows. */
fun entryMessage(item: Any): Message? = when (item) {
    is MessageEntry -> item.message
    is StickerEntry -> item.message
    is ReactionsEntry -> item.message
    else -> mediaMessage(item)
}

/** The message whose pictures, files or embeds a chat row shows. */
fun mediaMessage(item: Any): Message? = when (item) {
    is AttachmentEntry -> item.message
    is EmbedEntry -> item.message
    is MediaMosaicEntry -> item.message
    else -> null
}

private class Cover : ColorDrawable(0xFF1E1F22.toInt())

private val painted = java.util.Collections.newSetFromMap(WeakHashMap<View, Boolean>())

/** Paints [drawable] over a view until the plugin stops. */
fun View.over(drawable: Drawable?) {
    painted.add(this)
    foreground = drawable
}

/** Paints over a view until it is uncovered. */
fun View.cover(cover: Boolean) {
    if (cover != (foreground is Cover)) over(if (cover) Cover() else null)
}

/** Draws the picture at [url] over a view, or nothing when it is null. */
fun View.showOver(url: String?, round: Boolean) {
    if (getTag(OVER) == url) return
    setTag(OVER, url)
    over(null)
    if (url == null) return
    loadImage(url) { image ->
        if (getTag(OVER) != url) return@loadImage
        over(RoundedBitmapDrawableFactory.create(resources, image).apply { isCircular = round })
    }
}

private const val OVER = 0x7E0F0E0D
