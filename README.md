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
| Components | `CaptureService` (AccessibilityService), capture UI, save layer |
| State | source lost with the old build host — being restored |

The design and source tree existed at `~/contact-saver` on the old host; no APK was ever shipped from it, so this
repository is the first durable copy.

## Design notes

- Reads only view nodes the accessibility framework already exposes — it never touches WhatsApp storage or backups
- Writes only to the local phonebook via `ContactsContract`
- Deduplicates against the existing contacts before insert, so repeated passes are safe

## Build

Kotlin, standard Android Gradle project — `./gradlew assembleDebug`. Not yet verified on this host (no Android SDK
or build JDK installed here).
