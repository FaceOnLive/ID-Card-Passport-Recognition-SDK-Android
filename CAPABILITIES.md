# Demo capabilities (FaceSDK options)

Public options are a **keep-list** only (see SDK `docs/DOCUMENT_SDK_API_MANUAL.md`):

- `lang`
- `checks` (`sharp` / `glare` / `cover`)
- `checksStrict`
- `verifyStrict`
- `photo.cropped`
- `fine.mergeNames` — Merge names across sources (default **on**)
- `fine.qa.minDpi` (default **150**), `maxTilt` (default **10**), `margin` (default **0**)

Omitted options use **full** defaults: FullAuth identity + authenticity. Removed keys (`use`, `want`, `verify` list, `reply`, …) are ignored.

Long-press the home title or About tile to open **Scan settings**.
