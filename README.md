# IPTV Jade Lab

Simple browser-based test bench for community-listed TVB Jade HLS sources.

## Preview

To publish: GitHub → Settings → Pages → Deploy from a branch → main / (root).
Expected URL after successful GitHub Pages deployment: https://hisashi1992-lgtm.github.io/IPTV/

Note: The repository currently appears private; GitHub Pages availability depends on account permissions and repository visibility.

## GitHub source references

- https://github.com/iptv-org/iptv/blob/master/streams/hk.m3u
- https://github.com/alantang1977/iptvo/blob/main/IPTV.m3u
- https://github.com/IHKHK/hk-iptv/blob/main/hk_live.m3u
- https://github.com/s14685/tv/blob/main/iptvhk.txt

Sources are not verified live in Malaysia, and their rights to re-stream are not established. Testing does not bypass CORS, authentication, geoblocking, or other access controls.

## Technology

Static HTML + hls.js. Provides source selection, playback, status, errors, reload, fullscreen, and custom URL entry.