# Changelog

## Version 1.4.0

- desktop and Android check GitHub once a day for a newer release and show a small hint in the app
  bar, which opens the release page or hides that version; a switch in the sync settings turns
  the check off. Debug and modified builds never check
- updated dependencies: Kotlin 2.5.0, Compose Multiplatform 1.13.0 (material3 now stable), AGP
  9.5.3, Gradle 9.9.4, Ktor 3.6.2 and others; Android now compiles against SDK 37.2
- desktop: only one copy of the app runs at a time; a second one says so and closes, instead of
  sharing the database and reporting the first one's run as having ended unexpectedly
- the HTTP log no longer writes Nextcloud's session cookies

## Version 1.3.1 (31.10.2026)

- in the two-pane layout the calendar button is only in the day sidebar, no longer also beside
  the composer's date chip

## Version 1.3.0 (31.10.2026)

- editing a bit no longer loses the new bit being written: it is set aside (and named under the
  field) and comes back when the edit is saved or cancelled, across a restart too. Switching to
  another bit with unsaved changes asks to save, discard or keep editing
- a calendar beside the date chip (and the two-pane sidebar heading) picks any past day; Alt+C
  (⌃⌥C on a Mac) opens it, Enter confirms, Esc closes. Both day lists grow to and scroll to the
  picked day. Alt+C rather than Alt+D, which browsers keep for the address bar
- dependency updates: Kotlin 2.4.20, Compose Multiplatform 1.12.1, Gradle 9.8.0, AGP 9.4.1, Room
  3.0.3, Ktor 3.6.0, KSafe 3.3.0, sqlite-wasm 3.53.4 and smaller bumps. Gradle 9.8 and AGP 9.4 are
  newer than Kotlin 2.4.20 is tested against
- the browser tests run in headless Chrome instead of Firefox, which can no longer start pages
  from the command line on macOS 27
- web crash reports from Chrome and other V8 browsers no longer list the error's header as a frame
- the desktop icons follow each platform's guidelines: macOS renders its icon from an Icon
  Composer icon, Windows and Linux sit on their app icon grids; the window icon matches per OS

## Version 1.2.9 (31.08.2026)

- the coverage badges moved to a branch of their own. They had been committed back onto `main` by
  the run that generated them, which stopped working the moment `main` began taking changes only
  through a pull request — the push was refused and took the whole coverage job down with it, on a
  run where every test had passed. They are now published to a `badges` branch holding nothing but
  the two images, which needs no way around the rule rather than a hole kept open in it; the readme
  reads them from there. The run builds that commit out of git's plumbing instead of checking the
  branch out, so a job sitting on `main` never has to leave it, and it can tell whether the coverage
  moved by comparing what it built against what is already published
- a test run says how it went on its own page. All four suites — the JVM one, the browser, the
  Android host tests and the iOS simulator — end by adding up the JUnit XML Gradle leaves behind and
  writing the count onto the run summary, where a green tick used to be the whole story. A failing
  run names what failed and with what message, which is the case worth not having to open a log for,
  and the JVM job prints the coverage the badge is made from beside its count. It is written as a
  script the four jobs share rather than an action fetched from elsewhere, which would have wanted
  permission to write checks for something that only needs to write text. Nothing here fails a
  build: the step that runs the tests has already done that, and it runs whatever the outcome —
  a summary that appears only when everything passed would be missing exactly when it is wanted

## Version 1.2.8 (30.08.2026)

- a release now reaches Nextcloud without anyone carrying it there. The workflow already built
  everything a release is made of and left it as artifacts to be downloaded and uploaded again by
  hand; it now puts the whole set — the signed APK and the bundle, the ProGuard mapping, the three
  desktop distributables — into the shared folder itself, through the same
  `uploadReleasesToNextcloud` task that has always done it, rather than a second copy of the same
  WebDAV calls written out in the workflow. The task knows things worth not knowing twice: that an
  APK has to be wrapped in a zip on the way, because a browser on Android refuses to download a raw
  one, and that the folder to put it all in is spelled out rather than derived — the fallback it
  would otherwise use names a folder these releases have never gone to, and an upload to the wrong
  place is the one kind that succeeds quietlywhere
  - a debug APK is built alongside the signed one and goes up with the rest, which the workflow had
    not built at all. It stays off the public release page, and not only for tidiness: nothing
    declares a signing key for the debug build, so it is signed with the throwaway one the build
    tools invent when they find none — a different key on every runner, which Android will refuse
    to install over a build from anywhere else. As something to hand someone from the shared folder
    it is fine; as a public download it would be a stream of failed installs
  - the run summarises itself when it is done: what is sitting in the draft waiting to be
    published, and what went to the shared folder. Names only — nothing about where that folder is
    or which server holds it, since a run page on a public repository is readable by anyone. The
    address, the login, the password and the path are all held as secrets and masked wherever they
    would otherwise be printed, the path in its percent-encoded spelling as well, which is how it
    appears in the URL a failed upload reports and is not the spelling the masking would have
    caught
  - a rehearsal uploads nothing. It builds and assembles its page as before, but writing its files
    into the folder of a version nobody has released, indistinguishable from the real ones once
    they arrive, is not something to find out about later

## Version 1.2.7 (30.08.2026)

- the desktop app keeps the key to your sync password in the macOS Keychain again, as it always
  meant to. The step that trims the release build for packaging had taken out the parts of the
  library that talks to the system's own secret store — those calls come from the *native* side, so
  nothing in the app appeared to be using them — and the app was then told this computer has no such
  store. It did what it does on a machine that truly hasn't one: kept the key in a file of its own,
  readable by anything that can read your files as you. Only packaged builds were affected, never a
  build run from the sources, and only the key — the password itself was encrypted the whole time.
  The log now also says *why* the key ended up where it did, which is the line that would have shown
  this months ago
- the day lists no longer stop a month back. The strip of days in the composer and the day list
  beside the bits both ended thirty days ago, so a bit written before that could only be reached by
  scrolling the bits themselves, and a day further back could not be picked to write to at all. Both
  lists now count back another month whenever you scroll near their oldest day, for as long as you
  keep scrolling. The keys that move between days follow: Alt+← walks back as far as your oldest bit
  rather than stopping at the edge of the month, and Shift+Alt+← skips to the nearest day you wrote
  on however long ago that was, the lists reaching back to it as it lands (Ctrl+Alt on a Mac, as
  ever). And there is a way back: Esc, *All days* and the key for today each bring the day list home
  from wherever you scrolled it, even when there is no day selected for them to let go of, so no
  amount of scrolling into the past leaves you to drag your way out of it. The days it counted back
  to stay there to scroll down to again; only the position returns
- Esc takes one thing at a time. It had been the key for getting out of whatever you were in, but
  it only ever looked at the day and time you had picked: pressed with nothing picked it did nothing
  at all, which — now that the day lists go as far back as you scroll them — was exactly the press
  that wanted to bring them home. It now always does, and the things open over the screen each get
  their own press first: the shortcuts list, then the composer's date picker, then a bit being
  edited, and only then every day and now again. One press, one thing, in that order — so an Esc
  meant for the open picker closes it, where it used to leave it open and clear the day you were
  writing to instead. The sync popover answers to Esc as well now: it had been the one thing on
  screen the key did nothing to at all, neither closing it nor reaching past it. The sync settings
  sheet still wants its own Close button or a tap outside
  - nothing changed about how the day lists behave: the actions that bring them home, and the date
    steps and skips that move between days, now each say what they do in one state change
    (`movedTo`, `withDayListsHome`) instead of spelling it out at every call. The view model's
    side of bringing the days home has tests of its own, and the four view model tests share one
    main-thread harness — which also closes a teardown race that could fail whichever test ran
    next
- test coverage is measured now. `./gradlew :shared:jvmCoverageReport` runs the JVM tests and
  writes a JaCoCo report covering commonMain and jvmMain together, which is where all but a handful
  of the tests live anyway. Kover, the usual choice for a Kotlin Multiplatform project, cannot be
  applied here: it demands the project-level `android` extension that the new KMP library plugin
  never creates. Generated code is left out of the count — Room's implementations, `BuildInfo`, the
  Compose resource accessor, the compiler's lambda holders and the previews, none of which anyone
  writes or would test. It reports and nothing more; no build fails over a number. A GitHub Actions
  workflow runs the same task on `main` and on every pull request, keeps the full report as an
  artifact, and refreshes the coverage badges the readme shows
  - the targets that report cannot see are tested on their own: a second workflow runs the browser
    tests on the web target and the shared tests on an iOS simulator, and the Android target now
    runs them too. Enabling `withHostTest` on the Android library gives `commonTest` a run against
    the stubbed `android.jar` rather than a real JDK, which is where common code reaching for a JVM
    API that Android has not got would show up — no emulator involved; the instrumented variant is
    deliberately left off. 126 tests, and nothing that only passes because a desktop JVM was
    underneath them
- what a release is made of is built by the CI now. A pushed version tag — the step the release
  process already had — builds the desktop distributable for all three desktops and the signed
  Android APK and AAB, and leaves each as a downloadable artifact. Nothing is published from
  there; collecting them and uploading is still done by hand. The desktops are built one per
  runner because there is no cross-compiling here: `buildDesktopRelease` names its zip after the
  machine it ran on, so macOS, Windows and Linux each need their own. The macOS one is built on an
  arm64 runner and is neither signed nor notarized, which is what a locally built one has always
  been. Signing the Android build needs three secrets in the repository — the store and key
  passwords and the alias — written into the git-ignored `keystore.properties` for the build and
  deleted after it; the keystore itself is in the repository and always has been
  - the first run on the CI found a bug the release task had been carrying all along: a project
    without flavors holds its flavor name as the empty string, and the helpers that build the
    output paths test it for null, so the empty string took the flavored branch and asked for
    `bundle/Release` and `mapping/Release` rather than the lowercase folders the Android plugin
    actually writes. A Mac finds those anyway — its filesystem does not care about case — and a
    Linux runner does not, and a copy from a folder that is not there says nothing at all, so the
    build came back green having collected the APK alone. The AAB and the mapping had been
    arriving locally by the grace of the filesystem, which is a poor thing to build a release on.
    The workflow now also names the three files it expects, so a copy that quietly drops one
    fails instead of being uploaded
  - a tagged version gets a release page of its own, assembled by the same workflow: the three
    desktop zips and the APK to download, and this version's changelog entry as the notes, so what
    the page says and what the changelog says cannot drift apart. It arrives as a draft — nothing
    is public until someone has read it — and a tag whose version the changelog has no entry for
    fails the job rather than producing a page with nothing on it. The bundle and the mapping stay
    off it: an AAB cannot be installed from a download, and the mapping is the file that turns the
    obfuscated build back into readable names. Nextcloud still gets everything
  - the tag has to agree with the version the build was made from. Nothing carries a tag into the
    build — the artifacts are named after `AppConfig` — so a tag that says one version while
    `AppConfig` says another would have produced a page whose title and whose files disagreed, and
    nothing downstream would have noticed. And the whole chain can be rehearsed without tagging at
    all: run by hand it builds the same page from `AppConfig`'s version and marks it a rehearsal,
    which, being a draft, leaves not even a tag behind
  - the readme says how a release is made, which it never did: the version, the date on the
    changelog heading, the tag, where the artifacts are collected and the upload — the steps that
    until now lived only in the habit of the person doing them

## Version 1.2.6 (22.08.2026)

- updating the desktop app no longer takes your bits with it. It kept its database, its settings and
  its logs in a folder inside the installed program — inside `Conifer.app` itself on a Mac — and
  installing a new version replaces the program wholesale, so every update started from an empty
  screen. All of it now lives in the folder the system keeps for exactly this, per user and outside
  the app: `~/Library/Application Support/Conifer` on macOS, `%LOCALAPPDATA%\Conifer` on Windows,
  `~/.local/share/conifer` elsewhere. An installation that still has data beside it is moved across
  the first time the new version starts. The old place was also, on Windows and Linux, a folder the
  program had no business writing to at all — where an install belongs to the machine, the notes
  belong to whoever wrote them
- a nudged time can be handed back to the clock with a key of its own. Alt+N does for the time what
  Alt+T does for the day, so a time moved up or down while writing goes back to following the clock
  without giving up the day you were writing to (Ctrl+Alt+N on a Mac, like the rest of them)
- today and now are on letters, not only on Home and End. Going back to today was Alt+Home, and a
  Mac laptop has no Home key — it is fn+← there, which with the shortcut's own keys held down is no
  shortcut at all. T for today and N for now work on any keyboard; Home and End keep working where
  there are such keys

## Version 1.2.5 (16.08.2026)

- sync now follows the app rather than the clock. It used to run every five minutes for as long as
  the app had a process — which on a phone is long after you have put it away, so it kept syncing,
  and kept the phone awake for it, for bits nobody was reading. It syncs when you come back to the
  app instead, and every five minutes while you are in it. Coming back within those five minutes
  costs nothing, so turning the phone or glancing at another app does not start a round
- the app no longer says it went away unannounced when it was simply put away. It says goodbye in
  its log on leaving the screen, but a phone app put away is not stopped — its sync kept writing
  afterwards, burying the goodbye. That is noted where nothing can write over it now, so the notice
  means what it says again
- the bits of the day you left no longer stay standing behind the ones you picked. Opening the app
  and landing on a day sometimes left the previous list showing through underneath it — a second
  screenful of bits from other days, sitting still while the real list scrolled over them, until
  something emptied the list and swept them away. They were the bits on their way out: a bit leaving
  the list used to fade rather than go, and a whole list leaving at once left one of those fades
  hanging. A bit that goes is gone at once now, and the ones below it slide up into its place
- the notice about the last run's error no longer takes over the screen. An error is as long as it
  cares to be, and the notice grew to fit whatever it was handed — until *Share report* and
  *Dismiss* had been pushed off the bottom of the window and it could neither be sent nor got rid
  of. It now shows as much of the error as the window can spare; the report still carries the whole
  of it
- picking an exact time no longer takes the desktop app down with it. The dialog opens on its typed
  fields wherever there is a keyboard, which on the desktop is always, and in the packaged app those
  fields could not run at all: the step that trims the app for release had rewritten Material's own
  code into something the Java runtime refused. It is left alone now, and the app is no larger for
  it
- the shortcuts card no longer offers a *debug crash* button. It is there to end the run on purpose,
  which is how the notice above gets tried out, and it now shows up only in a build being worked on

## Version 1.2.4 (13.08.2026)

- turning the screen with the keyboard up no longer takes the app down with it. The new-bit field is
  given as many lines as the room left over affords it, so a screen put away lying down and picked
  up standing has the field come back a different size than it went — and a field of one line
  scrolls sideways where a taller one scrolls down, so it came back scrolling the wrong way, which
  was enough to end the run. It scrolls down now whatever its size: a one-line field looks exactly
  as it did, and a bit too long for the width wraps rather than running off the end
- opening the keyboard no longer pushes the newest bits out of sight. The composer grows by the
  height of the keyboard and takes that room off the list, and the list stayed where it was — so the
  bits at the bottom, the ones you had just been reading and had just written, slid behind it. The
  list now moves with it: whatever was at the bottom edge stays at the bottom edge, and putting the
  keyboard away hands the room back instead of leaving you a screenful further on
- the app now says when the last run ended badly. A crash was already being written down, into a
  file nobody was ever told about — the next start now says so on screen instead: when it happened
  and what the error was. It also notices the endings that leave nothing behind at all, where the
  app was closed by the system, killed for memory or stopped by something below it: the log now says
  goodbye whenever the app is put away, so one that simply stops means something. *Share report*
  hands the whole thing to the share sheet on a phone, drops it in a folder on the desktop or
  downloads it in a browser, and *Copy details* puts it on the clipboard instead: the build, what
  went wrong, and the log of that run — the part that says what the app had been doing — and nothing
  you have written. The notice stays until you dismiss it
- the log says which build wrote it. Its second line now names the version, the commit the app was
  built from and when it was built — so a log sent in can be lined up against what was actually
  shipped, instead of against a version number that covers a month of changes. A build made on
  someone's own machine from work in progress says so, since its commit describes source that exists
  nowhere else
- a crash is written down. A run that ended badly used to stop mid-sentence: the log said what the
  app had been doing and nothing said that it had died, so a log handed over afterwards had no
  answer for the one question worth asking. Now the error and its whole stack trace are the last
  thing that file gets, whichever part of the app it came out of — a thread, a background job, the
  screen itself. It goes to disk on the spot rather than queueing up behind the lines still in
  flight, because an app on its way out has no later. Nothing about the crash itself changes: it
  ends the same way it ended before, and the report your phone offers to send, the trace on the
  desktop console and the crash log on an iPhone are all still made
- a bit can be given an exact time. The slider moves in quarter hours, which is the right size for
  *about now* and the wrong one for *seven minutes past* — the time beside it opens a proper clock
  now, and the minute you set there is the minute the bit gets. It is your system's clock: twelve or
  twenty-four hours as your machine has it, opening on the keypad where there is a keyboard and on
  the dial where there is a finger. Nothing is kept until you press *Set time*, and the slider's
  thumb settles on the nearest quarter hour while the exact time is written out beside it
- the day sidebar's rows are a single line again. *Today* had been wrapping beside the current day
  and leaving that row twice as tall as the rest; where the system spells the short weekday out in
  full — *sábado*, *Jumamosi* — every row did it. Names with no room left are shortened to *sáb…*
  now, and the sidebar is a little wider
- text you have typed but not yet added is kept. Half a sentence in the field used to be gone the
  moment the app was recycled in the background, a desktop window was closed or a browser tab was
  reloaded — it is written down half a second after you stop typing now, and put back the next time
  the screen opens. The date and time you had picked come back with it, and an edit you were in the
  middle of comes back as that same edit rather than as a new bit. Adding the bit or cancelling the
  edit drops the draft, since by then you have said what you wanted done with it. It stays on the
  device: a draft is not a bit yet, so it is neither synced nor visible anywhere else
- on macOS the shortcuts have moved off ⌥ and onto **⌃⌥**: ⌃⌥←/→ for the day, ⌃⌥↑/↓ for the time,
  and likewise ⌃⌥Home, ⌃⌥0 and ⌃⌥H. ⌥←/→ is how that platform has moved and selected by word for as
  long as it has existed, and the screen was quietly swallowing it — it belongs to the text field
  again, wherever the cursor is. Nothing changes on Windows, Linux, Android or a browser on any of
  them, where Alt is nobody's and the keys stay as they were; the list of shortcuts (F1) writes out
  whichever of the two the machine you are reading it on actually answers to. An iPad with a
  keyboard counts as a Mac here, since its text editing does

## Version 1.2.3 (06.08.2026)

- saving an edited bit no longer throws the list around. The day filter and the date the composer
  writes with used to be one and the same, so starting an edit filtered the list to that bit's day
  and saving it lifted the filter again — the list was rebuilt twice around every edit, and the
  scroll position had nothing left to hold on to. They are two things now: the day lists (the day
  strip and the sidebar) filter, the date chip dates, and editing only ever borrows the chip. So
  the list stays exactly where it was, and a day you picked stays picked
- dates and times are written the way your own system writes them, instead of the way this app used
  to insist on. Half past two in the afternoon is *2:30 PM* where that is how the clock is read and
  *14:30* where it isn't; the sixth of August is *8/6* or *06.08* depending on which comes first
  where you are; and weekdays and months are named in your language. That covers the time on every
  bit, the day strip, the sidebar, the day headings over the list, the date chip, *last synced*, and
  the heading on a day copied to the clipboard. Each platform is asked in its own words — Android
  and
  iOS through ICU, the browser through `Intl`, desktop through Java's locale data
- what is *stored* has not changed and will not: the database, the sync files and the logs stay ISO,
  so a bit written on a German phone still reads back as the same day on an American one
- the shortcuts are written down: **Alt+H** (or F1) shows the whole list over the screen, grouped by
  what it acts on, and Esc or another Alt+H puts it away. While it is up the keyboard belongs to it,
  so nothing lands in the text field behind it. The keyboard icon that opens it appears only where
  there is a keyboard to use — never on a phone, and on a tablet as soon as one is plugged in and
  used
- days can be switched from the keyboard. Alt+←/→ steps back and forth a day the way the day strip
  runs — today at the right, the month behind it to the left — and holding one down walks through
  the
  month; Shift skips the empty days and goes straight to the next day that has bits. Alt+Home is
  today again, Alt+0 is all days, and Esc backs out of whatever you are in: the edit first, and
  after
  that everything you had picked at all — the day, the date and the time, so one press hands both
  back to the clock. Alt+PageUp/PageDown do what the arrows do, for anyone who wants Alt+←/→ left
  alone for jumping words. All of it works whether or not the text field has the cursor, and a step
  taken while writing leaves the list where it is — it re-dates the bit in hand, and only follows
  along if you were already looking at a single day
- Alt+↑/↓ nudges the time from anywhere on the screen too, not only from inside the text field. It
  and the day keys are one gesture — Alt and the arrows, the time one way and the day the other — so
  they are now one thing in one place, and neither of them needs the cursor to be anywhere in
  particular
- the tree of the empty state and the seedling above the oldest bit are much larger now, and each
  has a little scene of its own: leaves, pine nuts and — over the seedling — water and sparkles
  drift down behind it and out of the bottom, forever and never quite the same way twice. All emoji,
  no artwork. The tree takes only the room the pane has to spare beyond its message and steps aside
  altogether on a window as short as a phone in landscape with the keyboard up
- something lives in that tree. Every half minute or so a squirrel or a bird comes down it, bobbing
  along, and then bolts off to one side and out of the scene. Rarely enough that catching one still
  feels like catching it
- the seedling gets visitors of its own: a ladybug or a mouse wanders in from one side, goes round
  the foot of it — behind it and then in front, twice round — and wanders off out the other side
- a new bit that lands right below the last one in view is scrolled to properly. A few pixels of it
  peeking over the bottom edge counted as visible, so the list left it there, half under the input —
  the one place a bit just written must not be. It now has to be in view in full, clear of the
  bottom edge and of the top bar floating over the list, before the jump is considered unnecessary
- the date chip goes back to what it showed before an edit when the edit is saved or cancelled,
  instead of falling back to "now" — a day picked for the bits you are writing survives editing an
  older one in passing
- a bit written for a day other than the one the list is filtered to now pulls the filter to that
  day, so it can't be saved into thin air
- **back to now** next to the date chip no longer lifts the day filter as well; it clears the chip,
  which is what it sits next to. Use the selected day again (or *All days* in the sidebar) to see
  every day
- a long bit now wraps into several lines instead of scrolling sideways through a single one. How
  many depends on the room actually left — the window minus the keyboard, so a phone counts what it
  has while typing, not what it has with the keyboard away: two lines on a phone held upright or a
  small desktop window, five on a tall one, and a single line whenever what is left is as short as
  a phone in landscape
- the time nudge moved from ↑/↓ to **Alt+↑/↓** (⌥ on macOS), because in a field that can hold
  several lines the bare arrows belong to the cursor. Alt+↑/↓ move the time by 15 minutes wherever
  the cursor happens to be and leave it there, so a bit can be timed mid-sentence and typed on
- Enter submits the bit; Shift+Enter puts a line break in it

## Version 1.2.2 (03.08.2026)

- while typing a bit, ↑/↓ move its time by 15 minutes (one time slider step); ←/→ still move the
  cursor. Times off the quarter hour snap in the direction pressed (from 12:07, ↑ 12:15, ↓ 12:00),
  and 00:00/23:45 hold instead of rolling into the next day. Needs a hardware keyboard
- the bit list no longer jumps to the bottom while a sync is running; it re-anchors to the newest
  bit only on first load and when the day filter changes. Saving a bit the current filter hides no
  longer leaves it jumping on every update either
- on a wide window the bit list also scrolls when the drag starts in the empty margins beside the
  bits, not just on the bits themselves
- signing in to Nextcloud no longer stalls silently when the browser doesn't open (no AWT `BROWSE`
  support on Linux, a blocked popup on the web, a device with no browser). The sync panel shows the
  login URL with *Copy link* and *Try again*, and keeps polling, so the sign-in completes as soon as
  the URL is reached by any route
- fixed the weaker-credential-protection warning showed a literal backslash in "won\'t" — Compose
  resources don't unescape Android's `\'`

## Version 1.2.1 (01.08.2026)

- the packaged desktop release shipped with **no database at all**, so adding a bit did nothing and
  syncing had nothing to sync. Room 3 renamed its package to `androidx.room3` while the rule that
  keeps Room's generated code still said `androidx.room`, so it matched nothing and the shrinker
  deleted the database implementation, both DAOs and every migration. Room looks that generated
  code up by name at runtime, so nothing references it statically to save it from being deleted.
  Only the shrunk release build was ever affected - running from Gradle was always fine. Android
  release builds were never affected either, because Room ships this rule inside its Android
  artifact and a plain jar can't do that; the app's own copy of the rule carried the same outdated
  package name and has been corrected too
- dependency updates: Room 3.0.1, KSafe 3.0.0, Ktor 3.5.2, DataStore 1.3.0-alpha10 and Compose Hot
  Reload 1.2.0

## Version 1.2.0 (01.08.2026)

- groundwork for Nextcloud sync (spec §10 point ①): bits now carry sync bookkeeping (modification
  time and device, tombstone flag, dirty marker, remote ETag, fixed month bucket) — database
  schema v4 with a migration that keeps existing data and marks it for a first push
- new local sync state tables (bucket ETags, readable-day hashes and pending queue) with a
  dedicated sync DAO; deleting an already-synced bit now leaves a hidden tombstone instead of
  removing the row
- last-write-wins merge policy (per-bit, deterministic device-id tiebreaker) as pure, tested logic
- sync preferences (root ETag, last sync time, device id, server URL, app root) in a
  DataStore-backed store, wired per platform via the initializer pattern; on web they persist
  to localStorage (DataStore 1.3 WebLocalStorage)
- Nextcloud sync groundwork (spec §10 point ②): a Ktor-based WebDAV transport (`KtorWebDavStore`)
  implementing PROPFIND/GET/PUT/MKCOL and a bulk-upload fast path with automatic fallback, with a
  hand-rolled multistatus XML parser; verified against a real, containerized Nextcloud via
  Testcontainers
- Nextcloud sync engine (spec §10 point ③): `SyncEngine` runs the fast-path check, pull, push, and
  finalize steps against any `RemoteStore`, resolving conflicts through the last-write-wins merge
  policy and recovering from a stale ETag on push by refetching, merging, and retrying; bits'
  JSON wire format (`BitJson`, kotlinx.serialization) keeps the app's zoneless local date-time
  instead of the generic spec's zoned timestamps, so synced bits still can't drift across time
  zones; verified against an in-memory fake WebDAV server, including a genuine cross-device race
  and a sync aborted partway through
- readable module (spec §10 point ④): `ReadableRenderer`/`ReadableModule` render and upload one
  deterministic, human-readable Markdown file per day alongside the machine JSON (same data on
  any device always renders to identical bytes), skipping the upload whenever the rendered
  content hasn't actually changed since the last one (a pure-Kotlin SHA-256, no platform digest
  API needed)
- tombstone garbage collection (spec §10 point ⑤): a deleted bit's file is physically removed from
  the server (and its local row dropped) 90 days after the deletion itself was last pushed clean,
  run at most once a week as part of a normal sync
- Nextcloud Login Flow v2 and encrypted credential storage (spec §10 point ⑥): `LoginFlowV2` polls
  the stock Nextcloud login-flow endpoints for an app password without the app ever seeing the
  real one; `Credentials` stores it via KSafe (hardware-backed encryption per platform), wired in
  through the same per-platform initializer pattern as the rest of sync; a startup check logs a
  warning if the encryption key ever falls back to software-only storage instead of the platform's
  secure enclave/keystore
- sync requests now identify themselves as e.g. `Conifer (Android 36)` instead of Ktor's default
  `ktor-client`, so the app password shows up under a recognizable name in Nextcloud's
  Settings → Security device list (Nextcloud names the token after the `User-Agent` of the
  login-flow request)
- a full review pass over the sync stack (see `sync_review.md`) found and fixed: pull now
  downloads a bucket's files with parallelism ≤ 6 instead of one at a time; a brand-new server now
  gets the `.sync/meta/manifest.json` marker the spec calls for; re-pushing a bit now preserves any
  JSON fields a newer app version might have added instead of silently dropping them; a device
  returning from a long stretch offline no longer resurrects a post another device deleted and
  garbage-collected while it was away (a stopgap, not the full spec mitigation - still needs a
  settings UI to ask the user, see `sync_review.md` #1)
- sync settings UI wired up to the app bar, mirroring the mockup's sync entry point: a cloud icon
  (muted/tinted/spinning for disconnected/connected/syncing) opens a sheet to connect through
  Login Flow v2 in the system browser, change the destination folder ("app root") independently of
  reconnecting, trigger a manual sync, or disconnect; once connected, tapping the icon instead
  opens a short status glance - account, whether/when the last sync happened, "Sync now" and a way
  into the sync settings - with the troubleshooting fields (device id, app root, last sync/GC time,
  root ETag, last error, last tally) tucked behind an expand button in its header instead of
  always on screen
- on the widest windows (Material's large width class, 1200.dp — a maximized desktop or web
  window, an unfolded foldable in landscape) sync is no longer a sheet over the bits but a third
  pane to the right of them, opened and closed by the same cloud icon: status, account,
  "Sync now"/"Disconnect", the server and app-folder fields and the troubleshooting details all in
  one place, since a pane that is already on screen has no reason to keep half of itself behind a
  "Sync settings…" button.
  Crossing the breakpoint slides the pane in and out beside the day sidebar instead of snapping,
  and below it the glance/sheet is unchanged
- before connecting, warns and requires an explicit "connect anyway" confirmation if the resulting
  credentials would land in a weaker key custody than usual (e.g. no OS keyring reachable), instead
  of silently storing them less securely
- a log file per app start (`logs/conifer-<start time>.log`, keeping the newest 10 runs) recording
  what sync actually did, each line stamped with the local date and time: what triggered a round
  (manual, after an edit, periodic, after connecting, after an app-folder change), how long it took
  and what it moved, which buckets changed, when the fast path skipped the whole round, GC and
  readable-rendering passes, and every warning/error along the way. Written on Android (private
  `files/logs/`), iOS (`Documents/logs/`, so it comes along in a backup or file transfer) and
  desktop (next to the app's `data/` folder); the web target has no file system and keeps logging
  to the browser console only. Contains no credentials and no bit content: nothing in the sync
  stack logs an app password, poll token or login URL, every line additionally passes through a
  redactor for URL credentials/tokens echoed back by exceptions, and a bit that fails to parse is
  now logged by size instead of by dumping its JSON
- HTTP traffic now goes into that log file as well, tagged `[http]` so it can be read - or filtered
  out - on its own: method, URL, status and headers for every sync and login request. Bodies are
  deliberately left out (the Login Flow v2 poll response *is* the app password) and the
  `Authorization` header is replaced before a line is ever written, so the file still holds no
  credentials
- the packaged desktop release starts and can reach the network again. All of the following only
  ever went wrong in the shrunk release build and never when running from Gradle, so none of it
  showed up until the distributable itself was used:
  - every HTTP request failed on a missing Ktor engine, which is chosen at runtime through
    `ServiceLoader`, so nothing referenced it statically and the shrinker deleted it
  - the macOS app couldn't be started after unzipping the release zip, whose writer didn't record
    Unix permissions and so dropped the launcher's executable bit
  - the release build itself no longer fails outright on ProGuard warnings about OkHttp's
    optional TLS providers (Conscrypt, BouncyCastle, OpenJSSE), none of which are on the
    classpath

## Version 1.1.2 (17.07.2026)

- changed exported display of exported bits (show complete date dd.MM.yyyy)
- when editing a bits, the cursor in the text field is now always at the end of the text
- the keyboard now auto-capitalizes the start of sentences in the bit text field
- a selected date/time is kept after adding a bit, so several bits can be entered for the same
  date/time in a row
- the top bar is hidden while the keyboard is open, leaving more room for reading existing bits
- the day selection chips are more compact, showing weekday and date on a single line
- the day chip indicator now shows up to three dots: one for any bit, two when both morning and
  afternoon have one, three when the day additionally holds more than three bits
- the notification permission prompt is now a compact banner matching the mockup: bell icon,
  highlighted lead sentence, dashed border and an "Allow" button
- the date/time of a bit is now stored as a zone-less local date-time (database schema v3), so
  bits keep the day and time they were entered with even when the device's time zone changes
- after adding or editing a bit, the list now scrolls to that bit (unless it is already visible),
  so a bit saved with a custom date/time doesn't disappear off-screen
- the two-pane layout from the mockup: from Material's medium window width class up (600.dp — so
  desktop and web windows, tablets and unfolded foldables) a day sidebar sits next to the bits —
  "All days" plus the last 30 days, each with the day strip's dots and the number of bits written
  that day — and takes over
  the day selection from the composer's picker, leaving it with just the time slider; compact
  windows keep the single-pane layout with the day strip. Crossing the breakpoint — by resizing a
  desktop window, say — slides the sidebar in and out and collapses the day strip instead of
  snapping the whole layout over
- the desktop window can no longer be resized below 300 x 480 dp, where the layout starts to break
  down (still under the two-pane breakpoint, so the single-pane layout stays reachable)

## Version 1.1.1 (07.07.2026)

- reduced size of time slider thumb
- time of a bit is now in a column in front of the actual text
- adjusted padding of a card

## Version 1.1.0 (03.07.2026)

- major styling improvement
- editing and deleting of bits is now possible
- upgraded to Room 3 (androidx.room3), which unblocks the web target
- re-added a wasmJs web target via a new :webApp module; the web build uses Room's
  WebWorkerSQLiteDriver with a vendored sqlite-web worker (OPFS persistence)

## Version 1.0.0 (XX.XX.XXXX)

- refactored default kmp project layout added initializer functions and renamed default functions
  and classes
- added room database
- remove web target which are incompatible with room
- remove most expect actual declarations in favor for initializers
