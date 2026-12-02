# Android audio toolkit

An Android multimedia exercise with a music player, sound-effect buttons, and a microphone recorder.

## Implemented in the source

- Bottom navigation between player, sound-effects, and recorder fragments.
- Bundled music playback with play, pause, stop, looping, and progress display.
- Three bundled effects played through SoundPool.
- A microphone permission check and recording through MediaRecorder.
- Replay of the last recording from an app cache file.

The recorder uses 3GP with AMR-NB and overwrites one cache file. It is not a recording library, permanent archive, streaming service, or system-wide media player. The SeekBar is updated as progress; dragging it is not connected to seeking in the inspected code.

## Structure

`app/src/main/` contains the manifest, Kotlin activity/fragments, and XML resources. The raw resource directory contains the music and effect clips. `app/build.gradle.kts` declares the Android module, and `gradle/libs.versions.toml` defines shared dependency versions.

## Declared environment

- minSdk 26, targetSdk 36, and compileSdk 36.1.
- AGP 9.0.1 and Gradle 9.2.1 in the supplied build metadata.
- Java 11 source compatibility; Kotlin Android source and XML Views.
- AndroidX Core/AppCompat, Material Components, Activity, and ConstraintLayout.
- JUnit and Espresso template tests.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

The stop action replaces MediaPlayer without first releasing the old instance or restoring all playback state. Repeated play actions can schedule multiple progress callbacks, and the callbacks are not removed when the view is destroyed. Audio resources need lifecycle/audio-focus handling around navigation and interruptions.

SoundPool readiness is not checked before playback. Permission is requested through the activity while result handling is placed in the recorder fragment; verify or replace that flow with the Activity Result API. Guard against replay while recording, failed recording stops, and unavailable cache storage.

Add device-level permission, recording, interruption, and navigation tests. Verify the rights to all bundled audio before distribution; sample tests do not establish app correctness or media licensing.

## Attribution and audit scope

This repository is published under sanalif. This README does not replace existing source, template, or third-party attribution and does not claim sole authorship of bundled assets or framework scaffolding. Preserve those notices when reusing the project. No standalone project license was found in the inspected snapshot; dependency licenses or manifest metadata alone should not be treated as a grant for all repository content.

This documentation is based on static inspection of the collected default branch only. Other branches and Git history were not scanned. Runtime behavior was not tested, and no deployment readiness is claimed.
## Repository provenance

Original repository: `sanalif/Multimedia-android`. Preserve the original educational context, source credits, and contribution history.

## Repository identity

Current repository: `sanalif/android-audio-toolkit`. Original repository identifier: `Multimedia-android`. The original coursework context and contribution history are retained.
