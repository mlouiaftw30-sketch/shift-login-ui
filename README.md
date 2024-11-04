# Jetpack compose ui for the shared terminal

A small Compose app that walks a picker through pick, check and result, with the state held in one ViewModel.

## Decisions

**Everything runs on the device.** Workers start a shift on a shared handheld by showing their face rather than typing a badge number. A phone at the shared terminal should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `CheckViewModel` exposes a `StateFlow<CheckState>` (Idle, Working, Passed, Failed). The Compose screen renders each state, and the engine call runs on `FaceEngine.worker`, posting back to the flow.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.78 for matching and 0.50 for liveness are where I started.

**Gloves, helmets and hi-vis hoods are normal. Test with the real PPE before you pick a threshold.**

## Setup

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## Credit and related

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

Part of a bigger KYC flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).
