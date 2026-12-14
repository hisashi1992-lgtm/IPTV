# IPTV Main Source Policy

Established 2026-12-06.

## Preferred upstream references

1. [Alantang1977 / iptvo](https://github.com/alantang1977/iptvo)
   - [IPTV.m3u](https://github.com/alantang1977/iptvo/blob/main/IPTV.m3u)
   - [from-the-web/from-the-web.m3u](https://github.com/alantang1977/iptvo/blob/main/from-the-web/from-the-web.m3u)
2. [YueChan / Live](https://github.com/YueChan/Live)
   - [GNTV.m3u](https://github.com/YueChan/Live/blob/main/GNTV.m3u)
   - [IPTV.m3u](https://github.com/YueChan/Live/blob/main/IPTV.m3u)

## Additional monitored source

- [Nexonic IPTV](https://github.com/nexonic-technologies/nexonic-iptv): additional candidate reference, not an automatic import or proof of playback rights.

## Maintenance procedure

When a currently configured channel stops playing, check the latest versions of the preferred repositories and the additional monitored reference before looking elsewhere. Match the exact channel and intended language; verify that a replacement is authorized for the intended use, available in Malaysia, and compatible with HTTPS/HLS and browser playback. A playlist entry is not evidence of authorization or availability. Respect authentication, DRM, CORS, and geographic restrictions; do not bypass them.

Only replace the affected source after verification. Preserve the existing TVB Plus backup and normal player recovery behavior. Do not automatically import full playlists, add test panels or custom M3U8 input, or restore explicitly removed channels (including Astro AOD). If no verified replacement is available, report the failure rather than inserting an unverified source.

This file is a maintenance reference, not an in-app automatic updater. Separate monitoring may report changes without editing this repository. No runtime sources or player features are changed by this policy.

## Embedded playback only

Channel list entries must play inside the IPTV player. Do not substitute external broadcaster website links or redirects for playable stream URLs. Leave unverified channels out of the list.
