# Provenance — recovered from the APK

Everything in this repo is **recovered from a binary**, not the original tree. Read this before editing.

## How it was made

```bash
jadx 1.5.7 -d out --no-debug-info -j 2 AutoContactSaver-v0.2.9.apk
```

- Input: `AutoContactSaver-v0.2.9.apk`, 3.1 MB, three dex files, 1,854 classes total
- jadx finished with **77 errors** — a handful of methods could not be decompiled and appear as stubs; the app's own
  five classes all came out clean
- `AndroidManifest.xml` is decoded from the binary; comments are gone
- `res/` is the decoded resource set (layouts, drawables, values)
- `src/` holds only the app's own classes; androidx/kotlin library code was dropped

## What is here

| File | Size | Role |
|---|---|---|
| `MainActivity.java` | 33 KB | UI: source selector, capture list, prefix fields, save button |
| `CaptureService.java` | 15 KB | the AccessibilityService that reads the WhatsApp chat list |
| `ContactsSaver.java` | 13 KB | bulk insert through `ContactsContract` |
| `ContactStore.java` | 6 KB | captured-number store, dedupe against the phonebook |
| `MainActivity$onCreate$13$1$1.java` | 2 KB | a Kotlin lambda, already collapsed into an inner class |

`R.java` is deliberately absent — generated per build, ~147 KB of noise.

## Version discrepancy — worth knowing

The file is named **v0.2.9**, but its own manifest says:

- `versionCode="1"`, `versionName="0.1"`

So the artifact name and the embedded version disagree by several releases. Either the manifest was never bumped
while the filename was, or this is an early build renamed by hand. Nothing in the binary settles it.

## What the manifest proves

- `package="com.aether.contactsaver"` — already on the right namespace
- `minSdk 26`, `targetSdk 34`
- The accessibility service is declared with its config, plus notification access and contacts read/write

## What is not here

- **No Gradle project** — no `build.gradle.kts`, no wrapper; the original was Kotlin and jadx returns Java
- **Kotlin → Java loss**: local variable names gone (`p0`, `v2`), default arguments expanded, coroutines flattened
- **Comments and signing key**: none recovered, and the debug key died with the old host

## Verdict

**Reference source, not a buildable project.** Enough to read exactly how the capture and save paths work — and to
rebuild faithfully — but it will not compile until someone scaffolds a project and fixes the decompiler artefacts.
