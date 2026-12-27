# Canon EOS 550D / Rebel T2i notes

**Status: not yet tested on hardware.** ezSync was built and tested with a Nikon D810. Nothing in
the app is Nikon-specific apart from the first-run default profile, which now matches a Canon
EOS 550D with an ez Share card on its factory Wi-Fi settings. Treat everything below as the plan
for the first test, not as a result.

## Card and camera

| | |
|---|---|
| Camera | Canon EOS 550D, ez Share 32 GB SDHC card (LZeal DS100, FCC ID A7JEZS128) in the SD slot |
| Card Wi-Fi (factory) | SSID `ez Share`, password `88888888`, address `192.168.4.1` |
| Expected files | `DCIM/100CANON/IMG_xxxx.JPG` and, if RAW is on, `IMG_xxxx.CR2` |
| Firmware | Unknown until the first connection. Open Settings › Diagnostics after connecting. |

The card is an older generation than the LZ1801 used for development. Older firmware may only
offer the photo-gallery interface (`/photo?`), which ezSync's second adapter handles, but that
adapter has not been run against a real card. It lists no file sizes.

## Camera settings that matter

* **Auto power off: Disable** (Menu › Set-up 1). The card loses power when the camera sleeps.
* Card Wi-Fi switch on, camera on, wait about 25 seconds for the `ez Share` network to appear.
* Set the camera clock to the phone's time (see README).
* For a first test use **JPEG only**. CR2 files are large and the card is slow (about 1 MB/s).

## First test

1. Build the APK (see the workflow in `.github/workflows/build-apk.yml`) and install it.
2. Join `ez Share` in Android Wi-Fi settings. Keep "stay connected" if Android says no internet.
3. ezSync › Camera › Connect. Note which protocol it detects.
4. Browse `DCIM`, check thumbnails, import one JPEG by hand.
5. Start auto-sync, take two photos, confirm they arrive and any CR2 stays on the card.
6. If connecting fails or the card is reported unsupported, export the sanitised report from
   Settings › Diagnostics and use it to add a real fixture under
   `app/src/test/resources/fixtures/ezshare/`.

## Results

| Scenario | Result |
|---|---|
| Connect and detect protocol | Not yet performed |
| Browse folders and thumbnails | Not yet performed |
| Manual JPEG import | Not yet performed |
| JPEG-only auto-sync, CR2 left on card | Not yet performed |
| Camera standby / auto power off | Not yet performed |
