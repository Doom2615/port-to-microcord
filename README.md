# Equicord plugins for Microcord

Ports of [Equicord](https://github.com/Equicord/Equicord) plugins to [Microcord](https://github.com/microcord/microcord)'s
[plugin API](https://github.com/microcord/microcord/blob/master/docs/plugin-api.md). One APK per plugin.

| Plugin | What it does | Differences from Equicord |
| --- | --- | --- |
| ClearUrls | Removes tracking parameters from sent and edited links | Rule names must match a parameter in full |
| CopyUserUrls | Copy User URL in the user menu | |
| PolishWording | Apostrophes, contractions, capitals, periods | No period frequency or quick disable |
| SendTimestamps | `` `13:00` `` becomes a Discord timestamp | No date picker button |
| SilentMessage | Composer button to send silently | Toggle is not kept across restarts |
| TalkInReverse | Composer button to reverse your messages | |
| TextReplace | Your own find and replace rules | 5 rules, one scope for all, no "only if includes" |
| Unindent | Trims code block indentation | |
| ViewRaw | View Raw in the message menu | Messages only, shown as text rather than JSON |
| WriteUpperCase | Capitalizes sentences | |

## Build and test

Needs JDK 21 and the Android SDK (`ANDROID_HOME`, or `sdk.dir` in `local.properties`).

```bash
./gradlew testDebugUnitTest assembleRelease
```

APKs land in `<plugin>/build/outputs/apk/release/`. Install one, then enable it in Microcord under Settings > Plugins.

Release builds are signed with your machine's debug key. Android only installs an update signed with the same key,
so keep `~/.android/debug.keystore`.

The unit tests run each plugin against the real plugin API and `Message` class, with a stand-in for the app.
They do not replace a run on a phone: Android's regex engine and the composer and menu UI are only there.
To also test ClearUrls against the live rules, set `CLEARURLS_RULES` to a downloaded
[data.min.json](https://raw.githubusercontent.com/ClearURLs/Rules/master/data.min.json).

## License

GPL-3.0-or-later, like Equicord, whose authors wrote the originals (credited in each source file).
