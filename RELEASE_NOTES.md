## LogLens 2.0.0 · 26.66 and easier selection

- Added Minecraft 1.26.66 and 1.26.66.x to the package compatibility list; retained 1.26.62 support. No Minecraft function hooks or offsets are used.
- Select complete log lines with the square beside each line—no long-press needed. Checked selections survive filtering until the line ages out or selections are cleared.
- Added a Copy menu for checked lines, all filtered logs, or selected text snippets. Paste the copied text in any app. Oversized copies are refused with a prompt to save instead; Android 13+ marks clipboard data sensitive.
- Kept existing text snippets, filtering, pausing and Downloads export. The top toolbar scrolls horizontally on narrow screens.

Host tests, Android compilation, and package validation passed. This build has not been tested on a real Android device; please verify 26.66 loading, checkboxes, clipboard and Downloads export on your launcher. Logcat visibility still depends on Android and launcher restrictions.
