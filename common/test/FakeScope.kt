package dev.doom2615.equicord

import com.discord.models.message.Message
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginComposerContribution
import dev.mantikafasi.manticord.plugins.api.PluginSlashCommand
import dev.mantikafasi.manticord.plugins.api.PluginProfileContribution
import dev.mantikafasi.manticord.plugins.api.PluginMessageDecorator
import dev.mantikafasi.manticord.plugins.api.PluginMessageContribution
import dev.mantikafasi.manticord.plugins.api.PluginActivity
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuItem
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.PluginRegistration
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.lang.reflect.Proxy
import java.nio.file.Files

/** A stand-in for Microcord that records what a plugin registers and runs its interceptors. */
class FakeScope {
    val settings = mutableMapOf<String, Any>()
    val composers = mutableListOf<PluginComposerContribution>()
    val menuItems = mutableListOf<PluginContextMenuItem>()
    val commands = mutableListOf<PluginSlashCommand>()
    val decorators = mutableListOf<PluginMessageDecorator>()
    val messageViews = mutableListOf<PluginMessageContribution>()
    val profiles = mutableListOf<PluginProfileContribution>()
    val activities = mutableListOf<PluginActivity>()
    private val interceptors = mutableListOf<PluginMessageInterceptor>()

    @Suppress("UNCHECKED_CAST")
    private inline fun <reified T> fake(noinline call: (String, Array<Any?>) -> Any?): T =
        Proxy.newProxyInstance(T::class.java.classLoader, arrayOf(T::class.java)) { _, method, args ->
            call(method.name, (args ?: emptyArray<Any?>()) as Array<Any?>)
        } as T

    private val scope: PluginScope = fake { name, _ ->
        when (name) {
            "getSettings" -> fake<dev.mantikafasi.manticord.plugins.api.PluginSettings> { method, args ->
                if (method == "observeChanges") rx.Observable.never<String>()
                else settings[args[0]] ?: args[1].also { check(method.startsWith("get")) }
            }
            "getStorage" -> fake<dev.mantikafasi.manticord.plugins.api.PluginStorage> { _, _ ->
                Files.createTempDirectory("plugin").toFile()
            }
            "getUi" -> fake<dev.mantikafasi.manticord.plugins.api.PluginUi> { method, args ->
                when (method) {
                    "registerMessageInterceptor" -> interceptors.add(args[0] as PluginMessageInterceptor)
                    "registerComposer" -> composers.add(args[0] as PluginComposerContribution)
                    "registerContextMenuItem" -> menuItems.add(args[0] as PluginContextMenuItem)
                    "registerSlashCommand" -> commands.add(args[0] as PluginSlashCommand)
                    "registerMessageDecorator" -> decorators.add(args[0] as PluginMessageDecorator)
                    "registerMessage" -> messageViews.add(args[0] as PluginMessageContribution)
                    "registerProfile" -> profiles.add(args[0] as PluginProfileContribution)
                    else -> error("unexpected $method")
                }
                PluginRegistration {}
            }
            "getActivities" -> fake<dev.mantikafasi.manticord.plugins.api.PluginActivities> { method, args ->
                if (method.startsWith("setActivity")) activities.add(args[0] as PluginActivity)
                if (method.startsWith("clearActivity")) activities.clear()
                null
            }
            else -> error("unexpected $name")
        }
    }

    fun start(plugin: ManticordPlugin) = apply { plugin.start(scope).await() }

    @Suppress("UNCHECKED_CAST")
    fun intercept(message: Message, type: PluginMessageInterceptionType = PluginMessageInterceptionType.SEND) =
        interceptors.filter { type in it.types }.fold(message) { current, interceptor ->
            val field = interceptor.javaClass.declaredFields.first { Function1::class.java.isAssignableFrom(it.type) }
            field.isAccessible = true
            (field.get(interceptor) as (Message) -> Message)(current)
        }

    fun send(content: String): String = intercept(message(content)).content!!

    companion object {
        /** The host's real Message class with only its text set. */
        fun message(content: String): Message {
            val unsafeClass = Class.forName("sun.misc.Unsafe")
            val unsafe = unsafeClass.getDeclaredField("theUnsafe").apply { isAccessible = true }.get(null)
            val message = unsafeClass.getMethod("allocateInstance", Class::class.java)
                .invoke(unsafe, Message::class.java) as Message
            Message::class.java.getDeclaredField("content").apply { isAccessible = true }.set(message, content)
            return message
        }
    }
}
