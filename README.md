# IPTV

Browser-based HLS player with a dedicated mobile web app and F1 Race Centre.

## Preview

To publish: GitHub → Settings → Pages → Deploy from a branch → main / (root).
Expected URL after successful GitHub Pages deployment: https://hisashi1992-lgtm.github.io/IPTV/

GitHub Pages availability depends on repository settings and deployment status.

## GitHub source references

- https://github.com/iptv-org/iptv/blob/master/streams/hk.m3u
- https://github.com/alantang1977/iptvo/blob/main/IPTV.m3u
- https://github.com/IHKHK/hk-iptv/blob/main/hk_live.m3u
- https://github.com/s14685/tv/blob/main/iptvhk.txt

Sources are not verified live in Malaysia, and their rights to re-stream are not established. Playback does not bypass CORS, authentication, geoblocking, or other access controls.

## Technology

Static HTML + hls.js. Provides source selection, playback, status, errors, reload, and fullscreen.
## Three independent versions

| Version | Folder | Entry |
|---|---|---|
| Original web | root | [Web](./index.html) |
| Web App | `webapp/` | [Web App](./webapp/index.html) |
| F1 Race Centre | `f1/` | [Split view](./f1/index.html) |

The F1 version is an independent static page. It uses a 50/50 TV and race dashboard layout, with responsive stacking on narrow screens. Enter an authorized HTTPS HLS URL to play video. Experimental live timing and OpenF1 historical GPS replay are separate; live GPS is not implemented or verified. No build or APK is required.

## Main source maintenance

See [MAIN-SOURCES.md](./MAIN-SOURCES.md) for the two preferred upstream repositories and the channel replacement policy.

The mobile Web App also lists selected broadcaster-operated live pages as clearly marked external links. They open separately and do not enter the embedded player or its next-channel cycle. Availability depends on broadcaster restrictions.
