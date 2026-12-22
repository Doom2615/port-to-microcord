# Equicord plugins for Microcord

Ports of [Equicord](https://github.com/Equicord/Equicord) plugins to [Microcord](https://github.com/microcord/microcord)'s
[plugin API](https://github.com/microcord/microcord/blob/master/docs/plugin-api.md). One APK per plugin.

| Plugin | What it does | Differences from Equicord |
| --- | --- | --- |
| AccountPanelServerProfile | Opens your profile for a server from its menu |  |
| AlwaysTrust | Opens links without asking whether you trust the site | Trusts the sites of links you see in chat |
| Animalese | Speaks new messages in the open channel like an Animal Crossing villager |  |
| AnonymiseFileNames | Replaces the names of files you upload |  |
| AtSomeone | Replaces @someone with a random member mention |  |
| AutoDNDWhilePlaying | Changes your status while you play a game | Games Microcord itself reports |
| AutoJumpToMessage | Opens the channel of a new message by itself | Channels you list only |
| AutoZipper | Zips files of the types you choose before uploading them | Files up to 25 MB |
| BannersEverywhere | Shows profile banners behind names in the member list | Banners of profiles you opened, and everyone with a USRBG banner |
| BaseDecoder | Decodes Base64 text found in a message |  |
| BetterActivities | Shows every activity of a person on their profile |  |
| BetterBanReasons | Bans with one of your saved reasons |  |
| BetterBlockedUsers | Lets you search the people you blocked or ignored | A `/blocked` command |
| BetterInvites | Shows when an invite ends, who made it and what the server is like |  |
| BetterMutualServers | Shows your roles and join dates in mutual servers on a profile | Servers whose member data is loaded |
| BetterPollDetails | Shows poll votes and percentages before you vote | In lines under the poll |
| BetterRoleContext | Shows a role's color, icon, ID and members | A `/role` command |
| BetterSessions | Shows your logged-in devices with exact times, and your own names for them | A `/sessions` command |
| BetterTimeMention | Adds /time for durations and zoned times as Discord timestamps | A `/time` command instead of the `@time` menu |
| BiggerStreamPreview | Opens the preview of someone's stream full size |  |
| BlockKeywords | Hides the text of messages containing blocked words | Hides text only, not attachments |
| BlurNSFW | Covers pictures in age-restricted channels until you tap them |  |
| BypassPinPrompt | Pins or unpins a message without asking first | A separate menu entry |
| BypassStatus | Still tells you about chosen people and channels while you are in Do Not Disturb | On-screen notice with a sound |
| CallTimer | Shows how long people have been in a voice channel | Counted from when you first see them |
| CancelFriendRequest | Cancels a friend request you sent, from the user's menu |  |
| ChannelBadges | Marks channels by type, such as announcement, forum or age-restricted |  |
| ChannelTabs | Keeps the channels you choose one tap away | A tab list from the header, no tab bar |
| CharacterCounter | Counts characters while you type a message | No selected-text count |
| CleanChannelName | Removes emoji and decoration from channel names |  |
| CleanerChannelGroups | Hides every channel of a collapsed category, unread ones too |  |
| ClearUrls | Removes tracking parameters from links you send | Rule names must match a parameter in full |
| ClientSideBlock | Hides everything a person writes, without blocking them on Discord | Chat, member list and direct messages |
| ColorSighted | Makes every status icon a plain colored dot |  |
| CommandPalette | Finds channels, people, servers and actions from one search box |  |
| ContentWarning | Covers messages with words you choose until you tap them |  |
| CopyEmojiMarkdown | Copies the custom emojis of a message as text you can paste | In the message menu |
| CopyFileContents | Copies the text of a text attachment | Up to 1 MB per file |
| CopyProfileColors | Copies the colors of a profile theme |  |
| CopyStatusUrls | Copies the link in someone's custom status |  |
| CopyUserMention | Adds Copy User Mention to the user menu |  |
| CopyUserUrls | Adds Copy User URL to the user menu |  |
| CustomCommands | Your own slash commands that send saved text | 5 commands; re-enable the plugin after editing |
| CustomFolderIcons | Shows a picture you choose on a server folder |  |
| CustomRpc | Shows your own custom activity on your profile | No images |
| CustomStatusTimeouts | Sets a custom status that clears after any time you choose | A `/status` command |
| CustomTimestamps | Shows message times in your own format |  |
| CustomUserColors | Colors chosen usernames the way you want | Chat only, IDs typed in settings |
| Dearrow | Replaces clickbait YouTube titles and thumbnails with better ones |  |
| Declutter | Hides decorations such as name plates, server tags and boost icons |  |
| Decor | Shows avatar decorations people made with Decor | Shows them only; pick yours at decor.fieryflames.dev; still pictures |
| DisableCameras | Turns everyone's camera off when you join a call | Microcord's own hide-video setting, so it stays until you turn it off per user |
| DownloadAttachments | Downloads every attachment of a message | Android 9 and older may refuse |
| DraftNavigator | Lists your unsent drafts and opens their channels |  |
| DuplicateCategory | Copies a category with its permissions, and its channels if you want |  |
| EditUsers | Changes how a person's name and color look, only for you | Name and color; the avatar is in UserPFP |
| Equissant | Shows a croissant after every few taps |  |
| ExitSounds | Plays a soundboard sound when you leave voice | Any sound link; only you hear it |
| Experiments | Turns Discord experiments in Microcord on or off by name |  |
| ExportMessages | Saves a message as a text file in Downloads | One message at a time, no contact list |
| ExpressionManager | Copies emojis and stickers from messages into your servers | Emojis and still or animated stickers; no editing |
| FakeProfileThemes | Shows profile colors hidden in a bio, and makes that hidden text for your own | Colors people see need this plugin too |
| FastDeleteChannels | Deletes a channel from its menu | Asks once, because it cannot be undone |
| FavoriteAnything | Keeps any picture, video or file and sends it again | Links from Discord's server stop working after about a day, so files are saved on this phone up to 10 MB each |
| FileUpload | Uploads a message's files to your own file host and copies the links | Any host that takes a form upload, such as Zipline, set up in settings; no S3 or WebDAV |
| FindReply | Jumps to the first reply to a message |  |
| FixFileExtensions | Gives files you upload the ending that lets Discord show them |  |
| FolderNotificationSettings | Mutes, unmutes or reads every server in a folder |  |
| FollowVoiceUser | Joins the voice channel of a person you follow | Channels you can join only |
| FontLoader | Uses any Google Font in the app |  |
| ForceOwnerCrown | Shows the owner's crown next to their name in every server | Member list and chat |
| FrequentQuickSwitcher | Lists the channels you open most | A header button; counts from when you install it |
| FriendInvites | Makes, lists and revokes friend invite links |  |
| FriendshipRanks | Shows how long you have been friends next to their messages | Text label, no badge art |
| FriendTags | Tags friends and finds them by tag | A `/tagged` command instead of the quick switcher |
| FullVCPFP | Lets avatars fill the whole tile in a call |  |
| GameActivityToggle | Adds a header button that turns activity sharing on or off |  |
| Ghosted | Shows which direct messages wait for your answer | A header button with a count |
| GifCollections | Saves GIFs in named collections and sends them again | From message menus and `/gifs` |
| GifMaker | Puts a caption on a picture from a message and sends it as a GIF | One picture, no editor or moving frames |
| GithubRepos | Shows the public GitHub repositories of people who linked their account |  |
| GlobalBadges | Shows badges from other client mods on profiles | Badge names |
| GoogleThat | Adds /googlethat to send a search link |  |
| GreetStickerPicker | Lets you pick which sticker to wave with |  |
| GuildPickerDumper | Downloads every emoji and sticker of a server as a zip |  |
| HideMedia | Hides or shows the attachments and embeds of a message | From the message menu |
| HideMessages | Hides messages and direct messages until you restart |  |
| HideServers | Hides servers from the server list | Not from search |
| HomeTyping | Shows when someone is typing in your direct messages | On the direct message button |
| HopOn | Opens a link when a message in the open channel matches your pattern |  |
| Husk | Adds a button that reacts to the last message with your emoji |  |
| IconViewer | Lists every icon in Microcord and shows it large |  |
| IgnoreCalls | Silences calls from people and groups you choose | The caller is not told |
| ImageFilename | Shows the file names of images under a message |  |
| ImplicitRelationships | Lists people Discord thinks you know but who are not friends |  |
| Ingtoninator | Adds a button that puts -ington on a random word |  |
| InRole | Adds /inrole to list the loaded members of a role | Command only, loaded members only |
| InviteDefaults | Sets how long new invites last and how often they work |  |
| IrcColors | Gives every username its own color | Chat only |
| IRememberYou | Keeps a list of everyone you talk to and your servers, in case you lose the account | Saves to Downloads on request |
| JumpTo | Adds Jump To First Message to channel menus | First message only |
| KeyboardSounds | Plays a click for every key you type |  |
| KeywordNotify | Tells you when a message contains your keywords | On-screen notice, plain keywords |
| LastActive | Jumps to someone's last message in a channel or server |  |
| MarkdownTables | Lines up tables written in Markdown |  |
| MemberCount | Shows how many members a server has and how many are online | In the channel header |
| MessageColors | Shows color codes in messages in their color |  |
| MessageFetchTimer | Shows how long the messages of a channel took to load | In the channel header |
| MessageLatency | Marks messages that were slow to send | Text label |
| MessageLinkEmbeds | Shows what a linked message says | Text under the message; also does MessageLinkTooltip's job |
| MessageNotifier | Shows a notice when chosen people send a message | On-screen notice |
| MicLoopbackTester | Plays your microphone back to you | Hold headphones ready; not while in a call |
| MoreCommands | Adds choose, gettime, mock, morse and systeminfo commands | 5 commands, not the whole set |
| MoreStickers | Adds LINE sticker packs and sends their stickers | Packs from store.line.me; no Telegram, which needs a bot key |
| MoreUserTags | Tags owners, admins, moderators and webhooks in chat |  |
| Moyai | Plays a sound when a moyai is sent in the open channel | Messages only, not reactions |
| MusicControls | Adds a header button with controls for whatever is playing on your phone | Play, pause, next, previous; no lyrics |
| MutualGroupDms | Shows the group chats you share with a user on their profile | Profile section, not a tab |
| NewGuildSettings | Applies your notification settings to servers you join |  |
| NoPendingCount | Hides the counts on the friends and home tabs |  |
| NoProfileThemes | Removes profile colors from everyone but you |  |
| NoReplyMention | Stops your replies from pinging the person you answer | No per-user exceptions |
| NormalizeMessageLinks | Removes canary and ptb from message links | Received messages: new ones only, not loaded history |
| NoRoleHeaders | Removes the role headers from the member list |  |
| NoTypingAnimation | Stops the moving typing dots |  |
| OpenInMpv | Opens videos and audio of a message in mpv | Needs the mpv Android app |
| OverrideForumDefaults | Sets the layout and order of every forum you did not set yourself |  |
| PartyMode | Cycles the colors of the app through the rainbow |  |
| PauseInvitesForever | Pauses the invites of a server with no end date |  |
| PermissionsViewer | Shows the permissions of members and server roles | Server permissions only, no channel overrides |
| PetPet | Makes a head-pat GIF of someone's avatar | Users and links, not uploads |
| PinIcon | Marks pinned messages with a pin |  |
| PlatformIndicators | Shows which devices a message author is on |  |
| PolishWording | Fixes apostrophes, capitalization and punctuation in messages you send | No period frequency or quick disable |
| PreviewMessage | Shows how your message will look before you send it | In a dialog, with Discord's markdown for code only |
| ProfileSets | Saves your bio, pronouns and profile color and switches between them | No avatar or banner |
| QuickMention | Mentions the author of a message from its menu |  |
| QuickThemeSwitcher | Switches between the app's themes from a header button | Microcord's four themes |
| Quoter | Makes a picture of a message as a quote and sends it |  |
| RandomVoice | Adds a header button that joins a random voice channel | Skips empty and full channels; no other filters |
| ReadAllNotificationsButton | Adds a header button that marks everything as read |  |
| RecentDMSwitcher | Switches between the direct messages you used last | A header button instead of Ctrl+Tab |
| RelationshipNotifier | Tells you when a friend or server disappears from your list | Also fires when you remove or leave yourself; no group chats |
| RepeatMessages | Adds Repeat to the message menu to send a message again |  |
| ReplaceGoogleSearch | Searches the web for a message with your engine |  |
| ReplyPingControl | Choose whether replies to you ping you | New messages only |
| ReplyTimestamp | Shows when the message you see in a reply was sent |  |
| RevealAllSpoilers | Reveals every spoiler of a message or of the open channel | From the message menu |
| ReverseImageSearch | Searches the web for an attached image | One engine at a time, from settings |
| RichMagnetLinks | Shows magnet links by name and makes them open your torrent app |  |
| RichPresence | Shows what you play on Navidrome, Jellyfin, osu!, stats.fm or Gensokyo Radio on your profile | No Plex or AudioBookShelf |
| RoleColorEverywhere | Colors names by role in the voice list, direct mentions and message text |  |
| SaveFavoriteGIFs | Saves the links of your favorite GIFs to a file |  |
| ScheduledMessages | Sends a message later | A `/schedule` command; Microcord must be running at that time |
| SekaiStickers | Makes Project Sekai stickers with your own text |  |
| SendTimestamps | Turns `HH:MM` in your messages into Discord timestamps | No date picker |
| ServerInfo | Adds Server Info to the server menu |  |
| ServerListIndicators | Shows how many friends are online and how many servers you are in | Under the direct message button |
| ServerSearch | Finds one of your servers by name | A header button |
| ShowBadgesInChat | Shows the profile badges of authors next to their names | Badges every user object has; no Nitro or quest badges |
| ShowHiddenChannels | Lists the channels of a server you cannot open | A list from the server menu, not inside the channel list |
| ShowMessageEmbeds | Shows the title, text and picture of a link that has no embed |  |
| ShowMeYourName | Shows usernames next to nicknames in chat |  |
| ShowRolesInChat | Shows the highest role next to names in chat |  |
| ShowSongName | Shows the song instead of just Spotify in the member list |  |
| ShowTimeoutDuration | Shows how much longer a timeout lasts next to names in chat | Updates when the message redraws |
| Signature | Adds your signature to the end of messages you send |  |
| SilenceUsers | Ignores mentions from people you choose | New messages only |
| SilentMessage | Adds a button that sends the next message silently | Toggle not kept across restarts |
| Snowfall | Lets it snow over the app |  |
| SongLink | Opens a song on a page with links to every music service |  |
| SortFriends | Lists friend requests by the day they arrived | A `/friendrequests` command |
| SplitLargeMessages | Splits text over the limit into several messages | Tap the ✂ button instead of Send |
| SpotifyShareCommands | Adds commands that send the song you play on Spotify |  |
| StartupTimings | Adds `/startuptimings` to see how long the app took to start |  |
| StatusPresets | Saves custom statuses and sets them again later | A `/statuspreset` command |
| StatusWhileActive | Changes your status while you are in a voice channel |  |
| StickerBlocker | Hides stickers you block |  |
| Streaks | Counts how many days in a row you and a friend wrote to each other | Counted on this phone from when you install it, not synced with Equicord |
| TalkInReverse | Adds a button that reverses the messages you send |  |
| TextReplace | Replaces text in messages using your own rules | 5 rules, one scope for all; received messages: new ones only, not loaded history |
| TidalEmbeds | Plays TIDAL links from a message | Opens TIDAL's player page |
| Timezones | Shows the local time of people you choose | Zones typed in settings |
| ToastNotifications | Shows new messages as notices inside the app | No reply box |
| ToneIndicators | Explains tone indicators like /j under messages | Explanation under the message |
| TriviaAI | Asks an AI for the answer to a question in a message | Your own key for any OpenAI-style service; you see the answer, nothing is sent to the chat |
| Unindent | Trims leading indentation from code blocks | Received messages: new ones only, not loaded history |
| UnitConverter | Converts the units in a message | Temperature, length, mass |
| UniversalMention | Puts a mention of any user ID in your message | A `/mention` command |
| UnreadCountBadge | Shows how many unread messages a channel has | Counts loaded messages, so it stops at 50+ |
| UnsuppressEmbeds | Hides or brings back the embeds of a message | Your own messages, or any with Manage Messages |
| UrlHighlighter | Highlights links matching your patterns |  |
| UserMessagesPronouns | Shows pronouns next to names in chat | Loads one profile every 2 seconds |
| UserPFP | Shows custom avatars from UserPFP, or pictures you choose | Still pictures only |
| UserVoiceShow | Shows the voice channel a user is in on their profile |  |
| USRBG | Shows custom profile banners from USRBG | In a section of the profile |
| VcNarrator | Reads out who joins and leaves your voice channel | Checks every 2s, fixed wording |
| ViewIcons | Opens avatars and server icons at full size |  |
| ViewRaw | Adds View Raw to the message menu | Messages only, as text |
| VoiceChannelLog | Logs who joins, leaves and moves between voice channels | No soundboard or activity events; kept until restart |
| VoiceChatDoubleClick | Joins voice channels on a double tap instead of a single one |  |
| VoiceChatUtilities | Moves, mutes, deafens or disconnects everyone in a voice channel |  |
| VoiceJoinMessages | Tells you when a friend joins a voice channel | On-screen notice instead of a message |
| VoiceRejoin | Rejoins your last voice channel after a restart |  |
| VoiceStats | Shows how long you have been in voice with someone on their profile | Counts while Microcord runs |
| VolumeBooster | Raises a user's volume above the usual limit | Voice only, not streams |
| WaitForSlot | Joins a full voice channel as soon as someone leaves |  |
| WhitelistedEmojis | Shows custom emojis as text except the ones you allow | New messages only |
| WhosWatching | Shows who is watching your stream | Tap the header button while you stream |
| WigglyText | Wiggles text written between `~` signs, like `~hello~` | Others need the plugin to see it move |
| WriteUpperCase | Capitalizes the first letter of each sentence you send |  |
| ZipPreview | Lists the files inside a zip attachment | Names only, up to 25 MB |

## What is not ported

**Microcord already does it.** Look in Microcord's settings, or use the app as it is.

AlwaysExpandRoles, BetterSettings, ClientTheme, DirectFileDownload, FakeNitro, GifPaste, GifProviderSwitcher, HideChatButtons, ILoveSpam, ImageZoom, KeepCurrentChannel, LoginWithQR, MessageClickActions, MessagePeek, NoBlockedMessages, NoMosaic, PinDMs, PlainFolderIcon, ShikiCodeblocks, ShowConnections, SilentTyping, ThemeLibrary, TypingIndicator, TypingTweaks, ValidUser, VCPanelSettings, VoiceButtons, VoiceMessages, WhoReacted.

**There is an official Microcord plugin.** See [microcord/plugins](https://github.com/microcord/plugins).

MessageLogger, MessageLoggerEnhanced, MessageTranslate, MusicRichPresence, ReviewDB, Translate, Translate+.

**Another port here covers it**

BetterRoleDot → BetterRoleContext, ClickableRoles → InRole, DecodeBase64 → BaseDecoder, DownloadAllAttachments → DownloadAttachments, EquicordToolbox → CommandPalette, FlattenCopyServerInfo → ServerInfo, FriendCodes → FriendInvites, IgnoreActivities → GameActivityToggle, JumpToTop → JumpTo, MessageLinkTooltip → MessageLinkEmbeds, NotificationTitle → MessageNotifier, PingNotifications → KeywordNotify, RPCEditor → CustomRpc, SilentMessageToggle → SilentMessage, VoiceDownload → DownloadAttachments.

**Only makes sense on a computer or in a browser.** Keyboard, mouse, windows, developer tools, or other desktop programs.

CollapsibleUI, ConsoleJanitor, ConsoleShortcuts, CrashHandler, CursorBuddy, DevCompanion, DisableDeepLinks, DiscordDevBanner, DragFavoriteEmotes, Dragify, ElementHighlighter, EquibopStreamFixes, EquicordHelper, EquiTweaks, F8Break, FixCodeblockGap, FixSpotifyEmbeds, IdleAutoRestart, InstantScreenshare, KeyboardNavigation, LoadingQuotes, MiddleClickTweaks, NewPluginsManager, NoDevtoolsWarning, NoF1, NoMaskedUrlPaste, NoMiddleClickPaste, NoRPC, NoSystemBadge, NotificationVolume, OpenInApp, OrbolayBridge, QuickReply, ReactErrorDecoder, RemixRevived, ScreenRecorder, SearchFix, ShowAllMessageButtons, SidebarChat, SteamStatusSync, ThemeAttributes, Title, ToggleVideoBind, UserpluginInstaller, WebContextMenus, WebKeybinds, WebpackTarball, WebPWA, WebRichPresence, WebScreenShare, WebScreenShareFixes, XSOverlay.

**Changes a part of the app plugins cannot reach.** Microcord's plugin API has no way into these, and changing the app's own code from a plugin is not supported.

AddAttachments, AdvancedPermissions, AltKrispSwitch, AlwaysAnimate, AlwaysExpandProfiles, BetterAudioPlayer, BetterBackreading, BetterCommands, BetterFolders, BetterForwards, BetterGifAltText, BetterGifPicker, BetterImageEditor, BetterPlusReacts, BetterSearch, BetterUploadButton, BetterYouTubeEmbeds, BlockKrisp, ClipsEnhancements, ClipUpload, CustomIdle, CustomSounds, DisableCallIdle, DontRoundMyTimestamps, FavoriteEmojiFirst, FixImagesQuality, FullSearchContext, ImageLink, LimitlessScreenshare, MediaPlaybackSpeed, MentionAvatars, MessageBurst, MoreQuickReactions, MutedServersActivityBadge, NeverPausePreviews, NoNitroUpsell, NoOnboardingDelay, NoPushToTalk, NoServerEmojis, NoUnblockToJump, OnePingPerDM, PermissionFreeWill, PictureInPicture, ReactionTimestamps, SecretRingToneEnabler, SedEnhanced, ShowHiddenThings, ShowResourceChannels, SpotifyCrack, StickerPaste, StopAutoUnread, StreamerModeOn, StreamingCodecDisabler, SuperReactionTweaks, UnlimitedAccounts, UnlockedAvatarZoom, ValidReply, VoiceMessagesInBackground.

**Needs something a plugin cannot bring**

- InvisibleChat: its hidden-text encryption exists only as a JavaScript library
- SongSpotlight: its server only answers people signed in with its own Discord login
- VoiceMessageTranscriber: needs a speech model that is far too large for a plugin

**Left out on purpose**

- Questify: it completes Discord quests for you, which breaks Discord's rules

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
