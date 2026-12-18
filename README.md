<!-- faceonlive-brand:start -->
<p align="center">
  <a href="https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/faceonlive-banner.svg" alt="FaceOnLive" width="288" height="100"></a>
</p>

<p align="center">
<a href="https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/docs.svg" alt="Read the docs" width="137" height="28"></a>&nbsp;
<a href="https://huggingface.co/FaceOnLive"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/demos.svg" alt="Try live demos" width="142" height="28"></a>&nbsp;
<a href="https://faceonlive.com/contacts/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/evaluation.svg" alt="Request evaluation" width="152" height="28"></a>
<br>
<a href="https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android" title="FaceOnLive website"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/icons/faceonlive.svg" alt="FaceOnLive website" width="24" height="24"></a>&ensp;
<a href="mailto:contact@faceonlive.com" title="Email FaceOnLive"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/icons/email.svg" alt="Email FaceOnLive" width="24" height="24"></a>&ensp;
<a href="https://www.linkedin.com/company/faceonlive-sdk/" title="FaceOnLive on LinkedIn"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/icons/linkedin.svg" alt="FaceOnLive on LinkedIn" width="24" height="24"></a>&ensp;
<a href="https://x.com/face_on_live" title="FaceOnLive on X"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/icons/x.svg" alt="FaceOnLive on X" width="24" height="24"></a>&ensp;
<a href="https://huggingface.co/FaceOnLive" title="FaceOnLive on Hugging Face"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/icons/huggingface.svg" alt="FaceOnLive on Hugging Face" width="24" height="24"></a>
<br>
<a href="https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/agent-solutions-badge.png" alt="Agent Solutions" width="168" height="23" align="absmiddle"></a>&nbsp;
Self-hosted identity checks for AI agents via MCP and REST.
</p>

<p align="center"><sub><b>ID card, passport and driver license recognition for Android: OCR, MRZ reading and ID document liveness detection. On-premise / on-device, fully offline. FaceOnLive.</b></sub></p>

> Part of the [FaceOnLive](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) on-premises identity verification suite · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) · [ID-Card-Passport-Recognition-SDK-Android on GitHub](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android)
<!-- faceonlive-brand:end -->

# FaceOnLive ID Card, Passport & Driver License Recognition SDK for Android — OCR, MRZ & Document Liveness

<!-- faceonlive-overview:start -->
<p align="center">
<img src="https://img.shields.io/badge/platform-Android-7A5BC4?style=flat-square&logo=android&logoColor=white" alt="badge">
<img src="https://img.shields.io/badge/runs-100%25_offline-2A1E3D?style=flat-square" alt="badge">
<img src="https://img.shields.io/badge/by-FaceOnLive-EC8A3A?style=flat-square" alt="badge">
</p>

On-device **ID card, passport and driver license recognition SDK for Android**: OCR, MRZ reading and ID document liveness detection, fully offline.

| | |
| --- | --- |
| **Platform** | Android |
| **Integration** | AAR · Kotlin / Java |
| **Deployment** | On-device — runs inside your app, no backend needed |
| **Website** | [faceonlive.com](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) |

### Highlights

- **Document recognition** — ID cards, passports and driver licenses
- **Data extraction** — OCR, MRZ, barcode and QR fields
- **ID document liveness** — screening for copies and screen replays
- **Private by design** — offline, no cloud calls; documents stay on your device or server

### Use cases

eKYC / KYC onboarding · bank, fintech and telecom account opening · hotel, airport and visitor registration · age-restricted sales · document fraud screening.
<!-- faceonlive-overview:end -->

<!-- faceonlive-seo:start -->
## ID document recognition on Android: FAQ

**How do I scan ID cards, passports and driver licenses on Android?**
The SDK reads the document from the camera or an image and returns structured data: OCR for the printed fields, MRZ for passports and ID cards, and barcode or QR data. It runs on the phone with no cloud calls.

**Can it detect fake IDs (document forensics)?**
ID document liveness screens for copies and screen replays. With a Recognition + Liveness license it also reports document authenticity checks: physical document, security patterns, photo origin and barcode format. It is a visual authenticity check, not a lookup against the issuing authority.

**Does it work offline? Where do the ID images go?**
It works offline. Document images and extracted data stay on the device; nothing is sent to FaceOnLive.

**How do I verify that the person is the one on the ID?**
Read the document, check the selfie with face liveness, then match the selfie to the ID portrait. See the related repositories below for each step.

**How do I get a license?**
Request a trial at [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android). License keys are bound to your Android `applicationId`.

**Prefer an API to hosting it yourself?**
See the [hosted API option](https://solutions.faceonlive.si/hosted-api?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android): the same kinds of checks as REST endpoints, with nothing to host.

### Related repositories

| Need | Repository |
|---|---|
| Face recognition + liveness (Android) | [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android) |
| Face liveness / anti-spoofing (Android) | [Face-Liveness-Detection-SDK-Android](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android) |
| MRZ parser for passports and ID cards (Python + JS) | [mrz-parser](https://github.com/FaceOnLive/mrz-parser) |
| eKYC reference app (ID + selfie) | [ekyc-reference-app](https://github.com/FaceOnLive/ekyc-reference-app) |
| Python client for the Identity Hub API | [faceonlive-python](https://github.com/FaceOnLive/faceonlive-python) |
| eKYC, liveness and ID verification guides | [kyc-guides](https://github.com/FaceOnLive/kyc-guides) |
| Identity verification for AI agents (MCP) | [IDV-Agent](https://github.com/FaceOnLive/IDV-Agent) |

**Next step:** [read the Android docs](https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android#doc-android) or [request a trial](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android).

<!-- faceonlive-seo:end -->


> Drop `documentreadersdk.aar` into `libdocsdk/` → run on a **physical** phone (~10 min after Android Studio is ready).
> Jump: [Quick Start](#quick-start) · [Get the AAR](#get-the-aar-libdocsdk) · [Run the demo](#run-the-demo) · [License](#sdk-license) · [Integrate](#setup-on-your-own-app)

## Quick Start

Use this for the **sample app** (check each box in order).

- [ ] Clone ID-Document-Recognition-Android
- [ ] Android Studio with **JDK 17** (`compileOptions` / `jvmTarget` are 17)
- [ ] Download `documentreadersdk.aar` — [Get the AAR](#get-the-aar-libdocsdk)
- [ ] Place it at `libdocsdk/documentreadersdk.aar` (not a nested folder)
- [ ] Open **this** folder in Android Studio
- [ ] Connect a **physical arm64** phone (emulator is not recommended)
- [ ] Keep `applicationId` `com.facesdk.documentreader` for the demo license (until **12 Aug 2027**)
- [ ] Run the app and grant camera when asked
- [ ] Home status bar shows **Ready** → Camera / Gallery / About

> Own app? → [Setup on your own app](#setup-on-your-own-app).

## Features

| Feature | Supported |
| ------- | --------- |
| ID Card, Passport, and Driver License recognition | ✓ |
| MRZ, Barcode, QR, and OCR data extraction | ✓ |
| Live camera locate overlay + Capture | ✓ |
| Gallery (front required, back optional) | ✓ |
| Result (fields, Security, images, JSON) | ✓ |
| Authenticity / Security (document liveness) | ✓ |
| About | ✓ |

## Before you start

| Step | What you need |
| ---- | ------------- |
| 1 | Android Studio + **JDK 17** + a **physical device** (emulator is not recommended) |
| 2 | `documentreadersdk.aar` in `./libdocsdk/` — [Get the AAR](#get-the-aar-libdocsdk) |
| 3 | Demo license is already in the repo (`LICENSE_KEY` for `com.facesdk.documentreader`, valid until **12 August 2027**). Request a new key only if you change `applicationId` — [SDK License](#sdk-license) |

Camera and Gallery unlock when the status bar shows **Ready**.

### System requirements

`documentreadersdk.aar` includes native libs for **four** ABIs. The sample app filters to `arm64-v8a` so the debug APK stays smaller — that is not an SDK limit.

| Item | Minimum | Recommended |
| ---- | ------- | ----------- |
| Android Studio | AGP **8.5.2**, Gradle **8.7**, JDK **17** | Same |
| Android | API **24** (7.0); `compileSdk` / `targetSdk` **34** | API **29** (10) or newer |
| ABI | `arm64-v8a` (demo); AAR also has `armeabi-v7a`, `x86_64`, `x86` | `arm64-v8a` phones |
| RAM | 4 GB | 6 GB or more |
| CPU | 4+ cores | Mid-range SoC from ~2019 or newer |
| Camera | Rear camera | 1080p, autofocus |
| Device | Physical device | Same; emulator is not for camera |

---

## Get the AAR (`libdocsdk`)

`libdocsdk/documentreadersdk.aar` is empty on GitHub because the binary is too large. Gradle fails fast if the file is missing.

### Where to download

**Download `documentreadersdk.aar` from [Releases](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android/releases)**

### How to place it

```bash
cd ID-Card-Passport-Recognition-SDK-Android
```

1. Download `documentreadersdk.aar` from [Releases](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android/releases).
2. Put it **here** (not in a nested folder):

```text
ID-Document-Recognition-Android/
└── libdocsdk/
    └── documentreadersdk.aar
```

---

## Run the demo

1. Open **this** folder in Android Studio.
2. Select a physical device and Run. The demo already has a valid `LICENSE_KEY` for `com.facesdk.documentreader`.
3. Wait for the **status bar** at the bottom of Home: `Checking license…` → `Loading database…` → **Ready**. Camera and Gallery stay disabled until then.

Home tiles are one row under the title: **Camera** | **Gallery** | **About**.

- **Camera** — live document locate overlay; tap **Capture** when the score is ready (≥ 50%) to run on-device OCR, MRZ, barcode, and authenticity checks.
- **Gallery** — pick Front (required) and Back (optional), then Recognize for two-sided ID processing.
- **Result** — tabs **Result** / **Security** / **Images** / **Raw JSON** for fields, liveness, crops, and the full JSON response.

## SDK License

Licenses are **offline** and bound to your `applicationId`.

The sample app already includes a valid key for `com.facesdk.documentreader` (until **12 August 2027**). You only need a new key if you use a different `applicationId`.

### How to get a license

Please contact FaceOnLive to get a license for **your own app**.

### License capabilities (Recognition + Liveness)

After activation, `getLicenseStatus` reports what the key unlocks. Home shows the same summary on the status bar (for example **Ready · Recognition + Liveness**). About shows **License: …**.

| Capability | Meaning |
| ---------- | ------- |
| **Recognition** | OCR, MRZ, barcode/QR, and document type classification |
| **Liveness** (authenticity) | Document authenticity: physical document, security patterns, photo origin, barcode format |

Typical labels:

- **Recognition + Liveness** — full identity verification (Result + Liveness tabs)
- **Recognition** — OCR, MRZ, and barcode only; Security stays empty / not checked
- **Liveness** — authenticity / document liveness only; OCR/MRZ/barcode stays empty / not checked
- **Not licensed** — until you activate

---

## Setup on your own app

You need `libdocsdk/` (the AAR) and `com.facesdk.documentreadersdk.DocumentReaderSDK`. You do **not** need this demo’s `MainActivity` / `CameraActivity`.

1. Copy the `libdocsdk` folder into your project root and put `documentreadersdk.aar` inside it ([Get the AAR](#get-the-aar-libdocsdk)).
2. `settings.gradle`: `include ':libdocsdk'`
3. `app/build.gradle`: `minSdk 24`, `implementation project(':libdocsdk')`. Optional: `abiFilters 'arm64-v8a', 'armeabi-v7a', 'x86_64', 'x86'` (the AAR ships all four).
4. Request a license for **your** `applicationId`, not the demo’s.
5. Call `init` and all process methods **off the UI thread**.

---

## About SDK

```kotlin
import com.facesdk.documentreadersdk.DocumentReaderSDK
```

Call order (background thread): `getMachineCode` → `setActivation` → `init` → `getLicenseStatus` → `recognize` / `locateDocument`. `0` = `SDK_SUCCESS`. Process methods return JSON.

```kotlin
Thread {
    var ret = DocumentReaderSDK.setActivation(context, "FP1.…")
    if (ret == DocumentReaderSDK.SDK_SUCCESS) {
        ret = DocumentReaderSDK.init(context)
    }
}.start()
```

| Method | Role |
| ------ | ---- |
| `getMachineCode` / `setActivation` / `init` / `deinit` | License + engine lifecycle |
| `getLicenseStatus` | Recognition / Liveness flags + label |
| `locateDocument(bitmap)` | Live corners + score (overlay, no OCR) |
| `recognize(bitmap)` | OCR / MRZ / barcode from one image |
| `recognize(front, back, authenticity)` | Front + optional back; authenticity `"normal"` or `"none"` |
| `documentRecognition(front, back?)` | OCR / MRZ / barcode only |
| `documentLiveness(front, back?)` | Authenticity / security only |

| Code | Constant | Status |
| ---- | -------- | ------ |
| 0 | `SDK_SUCCESS` | Activate / init OK |
| 1 | `SDK_LICENSE_INVALID` | Invalid license |
| 2 | `SDK_LICENSE_EXPIRED` | Expired license |
| 3 | `SDK_NOT_ACTIVATED` | Not activated |
| 4 | `SDK_INIT_FAILED` | Init failed |

---

<!-- faceonlive-footer:start -->
---

## More from FaceOnLive

| Product | Platforms |
| ------- | --------- |
| **Face Recognition + Liveness** | [Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android) · [iOS](https://github.com/FaceOnLive/Face-Recognition-SDK-iOS) · [Flutter](https://github.com/FaceOnLive/Face-Recognition-SDK-Flutter) · [Linux](https://github.com/FaceOnLive/Face-Recognition-SDK-Linux) · [Windows](https://github.com/FaceOnLive/Face-Recognition-SDK-Windows) · [.NET](https://github.com/FaceOnLive/Face-Recognition-SDK-Windows-DotNet) |
| **Face Liveness Detection (anti-spoofing)** | [Android](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android) · [iOS](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-iOS) · [Linux](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Linux) |
| **ID Card, Passport & Driver License** | [Android](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android) · [iOS](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-iOS) · [Flutter](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Flutter) · [Linux](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Linux) · [Windows](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Windows) |
| **ID Document Liveness** | [Linux](https://github.com/FaceOnLive/ID-Document-Liveness-Detection-SDK-Linux) |
| **DeepFake Detection** | [Linux](https://github.com/FaceOnLive/DeepFake-Detection-SDK-Linux) |
| **AI agents & MCP** | [IDV-Agent](https://github.com/FaceOnLive/IDV-Agent) · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) |

**Website** [faceonlive.com](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) · **Docs** [solutions.faceonlive.si/docs](https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=ID-Card-Passport-Recognition-SDK-Android) · **Demos** [Hugging Face](https://huggingface.co/FaceOnLive) · **Contact** [contact@faceonlive.com](mailto:contact@faceonlive.com) · [LinkedIn](https://www.linkedin.com/company/faceonlive-sdk/) · [X](https://x.com/face_on_live)
<!-- faceonlive-footer:end -->
