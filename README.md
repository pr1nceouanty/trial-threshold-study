# Clinical trial visit (Android, Kotlin)

## The problem

Confirms the same participant attends each visit of a trial. Protocols forbid storing identifiable data you do not need. Store the result and the subject id, not the image.

## What this does

Helps you pick a match threshold for the participants from your own photos instead of guessing.

Select a batch of photos named `person_1.jpg`, `person_2.jpg` and so on. The app compares every pair, treats pairs with the same prefix as the same person, and sweeps thresholds to show false accept and false reject rates plus the equal-error point.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Try it

- **SDK:** Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Sync Gradle in Android Studio (JDK 17).
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## FAQ

**Who owns the face data?**
That belongs in the consent form and your data processing agreement, not in the README.

**What does equal-error mean?**
The point where false accepts and false rejects are about equal. It is a neutral starting value, not a final answer.

## More from FaceOnLive

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent. More on-device and server SDKs are at https://solutions.faceonlive.si.
