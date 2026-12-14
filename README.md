# Guardians and faces: step-up check

Asks a guardian for a face check only when a risk rule fires, so most sessions are never interrupted.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync. Deploy to a phone, not an emulator. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Questions

### What happens when a guardian is not recognised?

The app only says no match. The decision stays with the staff member at the gate, who can check ID the old way.

### Where do the rules come from?

They are my guess at sensible defaults. Replace them with whatever your fraud team actually sees.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `RiskRules.kt`
- `StepUpViewModel.kt`
- `Ui.kt`

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
