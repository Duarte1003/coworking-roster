# Coworking door (Android, Kotlin)

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

Keeps a small on-device gallery of members: enrol someone once, then ask who is this for any photo. The use case I had in mind: a wall tablet at the entrance identifies members and sends an unlock signal to the door controller.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## What I learned

- Ids are never reused, so do not assume a deleted record's id will come back.
- `identify` can return several candidates. Only the best one above your limit counts as a match.
- Enrol under the same conditions you will identify in, or scores drop.
- The tablet sits near a window in a lot of spaces. Backlight is the usual cause of misses, so angle it away from the glass.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.80 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Enrol and identify entirely on the device
- [ ] Edit name and note in place
- [ ] Search and page through the gallery
- [ ] Bulk import from a folder of photos
- [ ] Show the top three candidates, not only the best

## Running it

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Plug in an arm64 phone and run the `app` configuration.
- **Try it:** Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## See also

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
