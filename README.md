# Equicord plugins for Microcord

Ports of [Equicord](https://github.com/Equicord/Equicord) plugins to [Microcord](https://github.com/microcord/microcord)'s
[plugin API](https://github.com/microcord/microcord/blob/master/docs/plugin-api.md). One APK per plugin.

| Plugin | What it does | Differences from Equicord |
| --- | --- | --- |
| AtSomeone | Replaces @someone with a random member mention |  |
| BaseDecoder | Decodes Base64 text found in a message |  |
| BetterTimeMention | Adds /time for durations and zoned times as Discord timestamps | A `/time` command instead of the `@time` menu |
| BlockKeywords | Hides the text of messages containing blocked words | Hides text only, not attachments |
| CharacterCounter | Counts characters while you type a message | No selected-text count |
| ClearUrls | Removes tracking parameters from links you send | Rule names must match a parameter in full |
| CopyFileContents | Copies the text of a text attachment | Up to 1 MB per file |
| CopyProfileColors | Copies the colors of a profile theme |  |
| CopyUserMention | Adds Copy User Mention to the user menu |  |
| CopyUserUrls | Adds Copy User URL to the user menu |  |
| CustomCommands | Your own slash commands that send saved text | 5 commands; re-enable the plugin after editing |
| CustomRpc | Shows your own custom activity on your profile | No images |
| CustomTimestamps | Shows message times in your own format |  |
| CustomUserColors | Colors chosen usernames the way you want | Chat only, IDs typed in settings |
| DownloadAttachments | Downloads every attachment of a message | Android 9 and older may refuse |
| ExportMessages | Saves a message as a text file in Downloads | One message at a time, no contact list |
| FriendshipRanks | Shows how long you have been friends next to their messages | Text label, no badge art |
| GoogleThat | Adds /googlethat to send a search link |  |
| Ingtoninator | Adds a button that puts -ington on a random word |  |
| InRole | Adds /inrole to list the loaded members of a role | Command only, loaded members only |
| IrcColors | Gives every username its own color | Chat only |
| JumpTo | Adds Jump To First Message to channel menus | First message only |
| KeywordNotify | Tells you when a message contains your keywords | On-screen notice, plain keywords |
| MessageColors | Shows color codes in messages in their color |  |
| MessageLatency | Marks messages that were slow to send | Text label |
| MessageNotifier | Shows a notice when chosen people send a message | On-screen notice |
| MoreCommands | Adds choose, gettime, mock, morse and systeminfo commands | 5 commands, not the whole set |
| MoreUserTags | Tags owners, admins, moderators and webhooks in chat |  |
| Moyai | Plays a sound when a moyai is sent in the open channel | Messages only, not reactions |
| MutualGroupDms | Shows the group chats you share with a user on their profile | Profile section, not a tab |
| NoReplyMention | Stops your replies from pinging the person you answer | No per-user exceptions |
| NormalizeMessageLinks | Removes canary and ptb from message links | Received messages: new ones only, not loaded history |
| PermissionsViewer | Shows the permissions of members and server roles | Server permissions only, no channel overrides |
| PinIcon | Marks pinned messages with a pin |  |
| PlatformIndicators | Shows which devices a message author is on |  |
| PolishWording | Fixes apostrophes, capitalization and punctuation in messages you send | No period frequency or quick disable |
| RelationshipNotifier | Tells you when a friend or server disappears from your list | Also fires when you remove or leave yourself; no group chats |
| ReplaceGoogleSearch | Searches the web for a message with your engine |  |
| ReverseImageSearch | Searches the web for an attached image | One engine at a time, from settings |
| SendTimestamps | Turns `HH:MM` in your messages into Discord timestamps | No date picker |
| ServerInfo | Adds Server Info to the server menu |  |
| ShowMeYourName | Shows usernames next to nicknames in chat |  |
| ShowRolesInChat | Shows the highest role next to names in chat |  |
| ShowTimeoutDuration | Shows how much longer a timeout lasts next to names in chat | Updates when the message redraws |
| Signature | Adds your signature to the end of messages you send |  |
| SilentMessage | Adds a button that sends the next message silently | Toggle not kept across restarts |
| TalkInReverse | Adds a button that reverses the messages you send |  |
| TextReplace | Replaces text in messages using your own rules | 5 rules, one scope for all; received messages: new ones only, not loaded history |
| Timezones | Shows the local time of people you choose | Zones typed in settings |
| ToneIndicators | Explains tone indicators like /j under messages | Explanation under the message |
| Unindent | Trims leading indentation from code blocks | Received messages: new ones only, not loaded history |
| UnitConverter | Converts the units in a message | Temperature, length, mass |
| UrlHighlighter | Highlights links matching your patterns |  |
| UserVoiceShow | Shows the voice channel a user is in on their profile |  |
| VcNarrator | Reads out who joins and leaves your voice channel | Checks every 2s, fixed wording |
| ViewIcons | Opens avatars and server icons at full size |  |
| ViewRaw | Adds View Raw to the message menu | Messages only, as text |
| WriteUpperCase | Capitalizes the first letter of each sentence you send |  |
| ZipPreview | Lists the files inside a zip attachment | Names only, up to 25 MB |

## What is not ported

Left out:

- **Patches the app itself** (most of Equicord): UI tweaks, hidden channels, emoji and GIF pickers, voice and stream settings.
- **Has to send messages or change things on Discord by itself:** e.g. scheduled messages, split messages, repeat, friend invites.
- **Desktop or web only:** keybinds, hover actions, window and theme features.
- **Already official Microcord plugins:** MessageLogger, ReviewDB, Translate, Last.fm presence.
- **AnonymiseFileNames:** Microcord uploads the file's own name and ignores a plugin's rename.
- **PreviewMessage:** the published SDK leaves out the libraries its message renderer needs.
- **Would fit, not done yet:** ContentWarning, GithubRepos, ShowBadgesInChat, UserMessagesPronouns, VoiceChannelLog.
- **CopyEmojiMarkdown:** Microcord has no emoji menu for plugins to add to yet.

## Build and test

Maven Central can rate-limit a first build (HTTP 429); wait and run it again.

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
