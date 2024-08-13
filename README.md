# agent-check-ui

![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3DDC84) ![on-device](https://img.shields.io/badge/inference-on--device-orange)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

A small Compose app that walks a customer through pick, check and result, with the state held in one ViewModel.

`CheckViewModel` exposes a `StateFlow<CheckState>` (Idle, Working, Passed, Failed). The Compose screen renders each state, and the engine call runs on `FaceEngine.worker`, posting back to the flow.

## Architecture

```
  photo --> CheckViewModel --> FaceEngine.worker --> StateFlow<CheckState> --> Compose UI
```

Files:

- `App.kt`
- `CheckViewModel.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.82 | similarity needed to count as the same customer |
| `Policy.LIVENESS` | 0.55 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 12 | seconds before the same customer can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

## Build and run

- **SDK:** Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- **Licence:** Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## See also

- Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.
- Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
