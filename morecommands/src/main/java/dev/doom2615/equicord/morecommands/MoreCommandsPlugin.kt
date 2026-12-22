package dev.doom2615.equicord.morecommands

import android.os.Build
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSlashCommand
import java.util.Date
import rx.Completable

/** Port of Equicord's MoreCommands (Arjix, amy, Samu and others). */
class MoreCommandsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        val ui = scope.ui
        ui.registerSlashCommand(pluginSlashCommand("choose", "choose", "Picks one of the choices", {
            "I choose: ${choose(it.arguments["choices"] as String)}"
        }) { string("choices", "Comma separated", required = true) })
        ui.registerSlashCommand(pluginSlashCommand("gettime", "gettime", "Sends your current time", {
            "> **Current Time**: ${Date()}"
        }))
        ui.registerSlashCommand(pluginSlashCommand("mock", "mock", "sPoNgEbOb cAsE", {
            mock(it.arguments["text"] as String)
        }) { string("text", "Text to mock", required = true) })
        ui.registerSlashCommand(pluginSlashCommand("morse", "morse", "Encodes or decodes Morse code", {
            morse(it.arguments["text"] as String)
        }) { string("text", "Text or Morse code", required = true) })
        ui.registerSlashCommand(pluginSlashCommand("systeminfo", "systeminfo", "Sends your device information", {
            "> **Device**: ${Build.MANUFACTURER} ${Build.MODEL}\n> **Android**: ${Build.VERSION.RELEASE}"
        }))
    }
}

internal fun choose(choices: String) = choices.split(",").map(String::trim).filter(String::isNotEmpty).randomOrNull().orEmpty()

internal fun mock(text: String): String {
    var upper = false
    return text.map { char ->
        if (!char.isLetter()) return@map char
        upper = !upper
        if (upper) char.lowercaseChar() else char.uppercaseChar()
    }.joinToString("")
}

private val MORSE = (
    "a .- b -... c -.-. d -.. e . f ..-. g --. h .... i .. j .--- k -.- l .-.. m -- n -. o --- p .--. " +
        "q --.- r .-. s ... t - u ..- v ...- w .-- x -..- y -.-- z --.. 0 ----- 1 .---- 2 ..--- 3 ...-- " +
        "4 ....- 5 ..... 6 -.... 7 --... 8 ---.. 9 ----."
    ).split(" ").chunked(2).associate { it[0][0] to it[1] }
private val LETTERS = MORSE.entries.associate { it.value to it.key }

internal fun morse(text: String): String = if (text.all { it in ".-/ " }) {
    text.trim().split("/").joinToString(" ") { word ->
        word.trim().split(" ").mapNotNull { LETTERS[it] }.joinToString("")
    }
} else {
    text.lowercase().split(" ").joinToString(" / ") { word -> word.mapNotNull { MORSE[it] }.joinToString(" ") }
}
