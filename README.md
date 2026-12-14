# IPTV

Three independent, browser-based web apps in one repository. No build step or APK is required.

## Open a player

| Version | Live preview | Source |
| --- | --- | --- |
| TVB Multi Line | [Open](https://hisashi1992-lgtm.github.io/IPTV/) | [index.html](./index.html) |
| IPTV Web App | [Open](https://hisashi1992-lgtm.github.io/IPTV/webapp/) | [webapp/](./webapp/) |
| F1 Race Centre | [Open](https://hisashi1992-lgtm.github.io/IPTV/f1/) | [f1/](./f1/) |

- **TVB Multi Line:** standalone HLS television player.
- **Web App:** responsive television player with a web manifest, service worker, channel selection, fullscreen and playback controls.
- **F1 Race Centre:** independent split-view dashboard with beIN SPORTS XTRA video, experimental SignalR timing, lap history and driver telemetry. Video and timing availability are not verified; a channel listing does not guarantee race coverage.

## Repository layout

```text
IPTV/
├── index.html                TVB Multi Line
├── webapp/
│   ├── index.html            Main web app
│   ├── icon.svg
│   ├── icons/                Retained icon assets
│   ├── manifest.webmanifest
│   ├── sw.js
│   └── UI-SPEC.md
├── f1/
│   ├── index.html            Race Centre
│   └── assets/
├── MAIN-SOURCES.md           Source maintenance policy
└── README.md
```

Each version has its own entry point. Preserve these paths to avoid breaking existing bookmarks or installed web app shortcuts.

## Maintenance

- [Source policy and upstream references](./MAIN-SOURCES.md)
- [Web App UI specification](./webapp/UI-SPEC.md)

Verify authorization, browser compatibility and availability in Malaysia before replacing a stream. Respect authentication, DRM, CORS and geographical restrictions. Do not automatically import whole playlists.

## Deployment

GitHub Pages: Settings → Pages → Deploy from a branch → `main` → `/(root)`.

The links above are the expected Pages URLs; deployment and playback must be tested independently. The apps use static HTML, CSS and JavaScript with external browser libraries.
