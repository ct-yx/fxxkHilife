<p align="center">
  <img src="./docs/icon.png" alt="NexAudio Icon" width="128" height="128">
</p>

<h1 align="center">NexAudio｜声域</h1>

<p align="center">
  <b>An open-source offline controller for multiple earbud brands</b><br>
  <sub>No HUAWEI account · No ads · No cloud dependency · Direct Bluetooth SPP control</sub>
</p>

<p align="center">
  <a href="https://ct-yx.github.io/fxxkHilife/"><b>Project Home</b></a> ·
  <a href="./README.md">中文</a> ·
  <a href="https://github.com/ct-yx/fxxkHilife/releases/latest">Download latest</a> ·
  <a href="https://github.com/ct-yx/fxxkHilife/issues">Report / Join testing</a>
</p>

<p align="center">
  <b>QQ discussion group: 1158933825</b><br>
  <sub>Usage discussion · Crash reports · Bug feedback · Feature requests</sub>
</p>

> **Current development branch: `codex/nexaudio-rebrand`**
> The old Compose pages were removed from the production graph. The new presentation layer is rebuilt with Flutter Add-to-App and `prism_ui`.
> RFCOMM/SPP, model adapters, the foreground connection service and system tile remain native and are exposed through typed snapshots and semantic commands.

---

## Project home

Full introduction, download links, demos, and development logs are available on GitHub Pages:

<https://ct-yx.github.io/fxxkHilife/>

Current branch log: [`DEVELOPMENT_LOG.md`](./DEVELOPMENT_LOG.md) · Legacy history: [`docs/DEVELOPMENT_LOG_LEGACY.md`](./docs/DEVELOPMENT_LOG_LEGACY.md)

## Discussion and feedback

QQ discussion group: **1158933825**

Use the group to discuss usage, submit crash reports, report compatibility issues, and request new features. Include the earbud model, firmware, phone system, and app version when possible.


---

## Current development stage

- The Flutter pages, native UI interface and unified `EarbudRuntime` command seam are in place.
- GitHub Actions [46161073269](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269) passes `flutter pub get`, `flutter analyze`, the UI contract, Gradle tests, and both Debug/Release APK builds.
- The branding branch build [46232389144](https://github.com/ct-yx/fxxkHilife/actions/runs/46232389144) also passed; Debug and Release artifacts use the `NexAudio-` prefix.
- The current toolchain is Flutter 3.47.0, AGP 9.1.0, Gradle 9.3.1, and Kotlin 2.4.0. `prism_ui v0.1.3` is vendored with the Flutter 3.47 compatibility imports. Debug APK SHA-256: `64ea52912b9f16ff8399599ff4404c3e1e9a1ba501d21940e78fd0a06529e410`; Release APK SHA-256: `6781a5f300f70b7752dc839606d56a781405b2daf5954cb969ef4f2b2b788ab0`.
- Startup, scan, connection, read-back and background reconnect still need verification with the new APK.
- `codex/nexaudio-rebrand` is now the GitHub default branch; old branches remain available.

---

## What is this?

NexAudio is a third-party, open-source, offline control panel for multiple earbud brands. It aims to restore everyday earbud controls without requiring account login, vendor ecosystem services, network access, ads, or data upload.

It communicates with earbuds directly through classic Bluetooth **SPP / RFCOMM**. The protocol work is based on [OpenFreebuds](https://github.com/melianmiko/OpenFreebuds). The presentation layer is rebuilt independently in Flutter `prism_ui`; native code owns connection, device state and system services.

The project is still evolving quickly. Testers with more earbud models are very welcome to help verify protocol compatibility.

---

## Key features

- **UI refactor**: a new Flutter `prism_ui` presentation layer separates device status, controls, gestures, listening statistics, settings and diagnostics from the native connection runtime.

- **Connection and auto-connect**: scan HUAWEI / HONOR earbuds and save known devices; the foreground service detects saved earbuds already connected by Android Bluetooth and opens the app SPP control channel with backoff.
- **ANC / Awareness / Off**: switch ANC modes from the in-app pill slider, Quick Settings Tile, or persistent notification actions; on third-party Android phones, you can cycle ANC directly from the system quick settings panel without opening the app.
- **Low-latency / game mode**: manual switch plus optional auto low-latency; once the SPP control channel is connected, the app gives its write priority, verifies with a read-back, and retries only within a 10-second bounded window.
- **Battery and wearing state**: left/right/case battery levels, charging state, wearing detection, auto-pause.
- **Gestures and audio preferences**: double tap, triple tap, long press, swipe gestures, sound quality vs connectivity preference, EQ preset read/display/write/read-back sync, and voice prompt language read/write.
- **Dual Connect MVP**: reads the earbud-side dual-connect toggle and paired-device list, displays preferred/playing/connected/auto-connect states, and supports toggling the dual-connect switch, preferred device, connect/disconnect, and auto-connect flags. Android-side control remains a single active SPP session, with UI showing both system Bluetooth state and control-channel state.
- **Persistent notification and logs**: notification shows ANC, low-latency, sound quality, battery, and listening duration; debug terminal can inspect raw SPP logs, export logs, and write properties.
- **UI experience**: Flutter `prism_ui` owns theme and navigation while the native layer exposes typed snapshots and semantic commands.

---

## Demos

> Recorded on FreeBuds 6i. More previews are available on the [project home page](https://ct-yx.github.io/fxxkHilife/).

| Demo | File |
|------|------|
| First launch: permission guide, scan, and home flow | [`docs/demo_first_launch.mp4`](./docs/demo_first_launch.mp4) |
| Persistent notification status: ANC, low-latency, sound quality, battery, listening duration | [`docs/notification_status.jpg`](./docs/notification_status.jpg) |
| Auto low-latency / game mode after reconnecting to phone | [`docs/demo_auto_low_latency.mp4`](./docs/demo_auto_low_latency.mp4) |
| Switch ANC without opening the app | [`docs/demo_anc_without_app.mp4`](./docs/demo_anc_without_app.mp4) |

---

## Supported / planned-to-verify devices

> “Supported” means the app already has model detection and capability tables. Actual behavior may vary by firmware, region, and Android Bluetooth stack.
> **Main tested device: FreeBuds 6i. Other models need tester feedback.**

| Device | Status | Notes |
|--------|--------|-------|
| HUAWEI FreeBuds 6i | Tested | Main development device; ANC, gestures, battery, low-latency, and sound preference are being continuously tuned |
| HUAWEI FreeBuds 7i | Temporary conservative profile, full adaptation pending | A reduced capability table lowers initialization pressure and hides the unverified auto-pause option; full adaptation needs more hardware logs |
| HUAWEI FreeBuds 5i | Capability table ready, needs testing | ANC, ANC level, gestures, sound preference, low-latency |
| HUAWEI FreeBuds 3 | Upstream profile migrated, Android testing pending | Battery, wear detection, double-tap actions, voice language; SPP channel 1 |
| HONOR Earbuds S2 | Upstream profile migrated, Android testing pending | Device info, battery, wear detection, ANC level, voice language; no gesture/auto-pause configuration |
| HUAWEI FreeBuds Pro 5 | Upstream profile migrated, Android testing pending | Reuses the Pro 3 ANC, EQ, dual-connect, wear, gesture, and low-latency profile |
| HUAWEI FreeClip 2 | Upstream profile migrated, Android testing pending | No traditional ANC; gestures, EQ, dual-connect, low-latency, auto-pause, and wear detection |
| HUAWEI FreeBuds 4i / HONOR Earbuds 2 / 2 Lite / SE | Capability table ready, needs testing | Basic ANC, battery, wear detection, double/long tap, auto-pause |
| HUAWEI FreeBuds Pro | Capability table ready, needs testing | ANC, voice boost, swipe/long press, dual-connect capabilities may vary |
| HUAWEI FreeBuds Pro 2 | Capability table ready, needs testing | ANC, gestures, sound preference, EQ, dual-connect need verification |
| HUAWEI FreeBuds Pro 3 / Pro 4 / FreeClip | Capability table ready, needs testing | Newer devices with more capabilities; tester feedback is especially useful |
| HUAWEI FreeBuds SE / SE 2 / SE 4 | Capability table ready, needs testing | SE models differ significantly in available capabilities |
| HUAWEI FreeBuds Studio | Capability table ready, needs testing | Headphones; battery and wearing behavior differ from TWS earbuds |
| HUAWEI FreeLace Pro / Pro 2 | Capability table ready, needs testing | Neckband devices; some TWS features do not apply |
| Other HUAWEI / HONOR Earbuds | Can try scanning | Unknown models are not forced through every Handler; model, capability, and connection logs are welcome |

---

## Testers wanted

If you own any of the devices above, especially **FreeBuds 5i / Pro series / SE series / FreeClip / FreeLace**, testing feedback is very helpful.

Please include:

1. Earbud model and firmware version
2. Phone model, Android version / ROM
3. App version (v4.2.0+ logs include it automatically)
4. Which features work and which do not
5. Exported log from the in-app “Share log” action
6. For connection issues, whether Android system Bluetooth already shows the earbuds as connected

Feedback:

- GitHub Issues: <https://github.com/ct-yx/fxxkHilife/issues>
- Releases: <https://github.com/ct-yx/fxxkHilife/releases>

---

## Known limitations

- The control channel currently depends on classic Bluetooth SPP; some Android ROMs may restrict background Bluetooth behavior.
- Different firmware versions may respond differently to the same commands; untested models use conservative capabilities and need targeted verification for additional features.
- Battery, ANC, and gesture capabilities are filtered by model, but the capability table still needs calibration from real devices.
- EQ Preset now supports state reads, option display, built-in and verified compatibility preset writes, and read-back sync. Custom EQ currently only displays the custom rows and saved state reported by the earbuds; unknown custom payload writes are intentionally not sent.
- Dual Connect is an MVP: earbud-side dual-connect state is readable/writable, but Android control remains on one stable active SPP session. If a phone Bluetooth stack cannot maintain multiple SPP links reliably, the app degrades to system connection display plus current-device control.
- The new UI includes the Flutter engine, Dart AOT, and multiple ABI native libraries. The current universal APK is therefore larger than the old native UI; ABI splits or per-ABI releases remain a separate optimization task.
- This is not an official app and does not guarantee feature parity with the official HiLife / AI Life app.

---

## Build

```bash
git clone https://github.com/ct-yx/fxxkHilife.git
cd fxxkHilife
cd flutter_ui && flutter pub get && cd ..
./gradlew :app:assembleDebug
```

Branch and tag builds run on GitHub Actions. Download development builds from Actions artifacts and stable builds from Releases.

---

## Legal, privacy, and disclaimer

Original project code is released under [GPL-3.0-or-later](./LICENSE). The complete terms covering project identity, licensing, reverse-engineering boundaries, device and firmware risks, updates, log privacy, QQ rules, feedback licensing, warranties, and liability are in [`docs/LEGAL_EN.md`](./docs/LEGAL_EN.md), with the Chinese version in [`docs/LEGAL.md`](./docs/LEGAL.md).

This project is not affiliated with HUAWEI or HONOR. Review and redact diagnostic logs before sharing; they may contain earbud name, firmware, Bluetooth address, connection data, stack traces, and raw protocol hex data when explicitly enabled.
