# Auto Contact Saver

Saves unsaved WhatsApp numbers into the phonebook, by reading what is already on screen — no WhatsApp internals, no
root, no backup files.

## How it works

1. **Source selector** — WhatsApp or WhatsApp Business; the app reads that package's chat list
2. **Capture** — an `AccessibilityService` walks the visible chat list, matches phone-shaped text in the nodes and
   filters out numbers already in your contacts
3. **Optional auto-scroll** — "keep scrolling" mode scrolls the list itself and captures as it goes, with a live
   counter, until you hit Stop
4. **Review** — press Back and the captured numbers appear in the app, new entries badged
5. **Save** — one button bulk-inserts them through `ContactsContract`, with a name prefix (`WA_…`) and/or a number
   prefix (`+91…`), your choice

## Status

| Item | Value |
|---|---|
| Package | `com.aether.contactsaver` |
| Last build | `AutoContactSaver-v0.2.9.apk` (3.1 MB) — attached to the `v0.2.9` release |
| Manifest version | `versionCode 1`, `versionName 0.1` — the APK's name runs ahead of its own manifest |
| Source | recovered from the APK, see `NOTES.md` |

The original tree lived at `~/contact-saver` on the host that is now gone. Everything in `src/` and `res/` was
recovered by decompiling the shipped APK, so it is reference source rather than the original project.

## Layout

```
src/com/aether/contactsaver/   the app's five classes
res/                           layouts, drawables, values
AndroidManifest.xml            decoded manifest
NOTES.md                       provenance and limits — read before editing
```

## Design notes

- Reads only view nodes the accessibility framework already exposes — it never touches WhatsApp storage or backups
- Writes only to the local phonebook via `ContactsContract`
- Deduplicates against the existing contacts before insert, so repeated passes are safe

## Build

Needs an Android SDK and JDK, neither of which is on this host — nothing here compiles yet. The rebuild path is the
same as Castiv: scaffold a Gradle project on `com.aether.contactsaver`, port `CaptureService` first (the a11y
capture is the part that actually works on device), then `./gradlew assembleDebug`.
