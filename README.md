# LogLens 2.0.0

LogLens is a standalone local logcat viewer for LeviLauncher. It displays color-coded, current-process logs, with filters, checkbox selection, clipboard copying and text-file export. A draggable **LOG** button keeps it close at hand while you play.

**Author:** Zxwmwmwm
**Platform:** Android ARM64; Android 8.0 or later
**Minecraft Bedrock:** 1.26.62 / 1.26.62.x and 1.26.66 / 1.26.66.x (26.66 has not yet been tested on a device)

## Install

Download `LogLens.levipack` from the [latest release](https://github.com/Zxwmwmwm/LogLens/releases/latest), import it using LeviLauncher's mod manager, enable it, then start Minecraft. Tap the draggable **LOG** button. LogLens is separate from LumaUI and has no gameplay features. On a narrow screen, swipe the top toolbar horizontally to find all controls.

## Select, copy and save

- Tap the **square beside each log line** to select or deselect it. No long-press is needed for whole lines. Selections remain when filters change, but are removed if their lines age out of the 2,000-line buffer or you clear the viewer.
- Tap **Copy → Copy selected lines**, then paste into any app. **Copy filtered logs** copies what is currently displayed. **Copy selected text** copies the optional text snippets described below. Very large clipboard requests are refused rather than silently truncated; use Save instead.
- Tap **Save → Save selected lines** or **Save filtered logs** to export a UTF-8 `.txt` file to Downloads. You can also **Select all filtered lines** or **Clear selections** from this menu. Selected-line copy and save include checked lines hidden by a later filter, in original log order.
- To collect only portions of lines, pause and long-press text to use Android's selection handles. Under **Save**, use **Add selected text to collection** and **Save selected text**. This optional text-selection feature remains separate from the checkbox selection.

Android 10+ exports to Downloads using MediaStore. On Android 9, the launcher needs permission to write shared storage. Errors are reported; if saving is blocked, try copying a smaller selection. Logs can contain sensitive account data, identifiers or tokens: review before sharing. Clipboard copies are marked sensitive on Android 13+, but pasted content is still visible to the destination app and system clipboard.

## Interface and filters

- Use severity, keyword and comma-separated blacklist filters. Tap **⋮** for tag filtering, regex, case sensitivity and auto-scroll.
- Severity colors indicate Android log priorities, not verified feature status. A `+` means minimum level: `W+` includes warnings, errors and fatal logs.
- LogLens reads `logcat -v threadtime --pid <current process>`, subject to Android permissions. It cannot guarantee messages from other processes or buffers.
- Pause freezes the displayed buffer. Incoming lines wait in a bounded queue; if it fills, the status shows a dropped count. Resume processes the backlog. Clear affects LogLens's in-memory buffer only.
- At most 2,000 lines are retained, and individual lines are truncated after 4,096 characters. Export to save logs persistently.

## Compatibility and validation

The 26.66 manifest restriction is updated. LogLens uses Android logcat and the launcher's overlay manager; it does **not** hook Minecraft functions or require offsets from `libminecraftpe.so`. The supplied 26.66 library was checked as Android ARM64, but that does not prove runtime compatibility. Host selection tests, Android compilation, and package checks do not replace testing on an actual device. Compatibility also depends on the launcher exposing its internal `InbuiltOverlayManager`.

## Build

Linux, Android NDK r28c, JDK, Python 3, Android platform `android.jar`, and an R8 jar containing D8:

```sh
bash tests/run.sh
ANDROID_NDK_HOME=/path/to/android-ndk-r28c \
ANDROID_JAR=/path/to/android.jar \
R8_JAR=/path/to/r8.jar ./build.sh
```

The build produces `artifacts/libLogLens.so` and `artifacts/LogLens.levipack`. The loader uses `InMemoryDexClassLoader` and the launcher's internal overlay manager.

## License

LogLens is available under the [MIT License](LICENSE).
