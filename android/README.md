# Legacy Android source (archived from active builds)

The active IPTV Multi-Format version is now [the web version](../multi-format/index.html). APK workflow retired; source retained for history. No new APK is requested.

# IPTV Multi-Format (Android)

Independent Android app, package com.chester.iptvnative. The original Web App is untouched. Uses Android Media3 1.6.1, HLS, DASH and progressive MPEG-TS/FLV where supported. HTTP allowed for compatible user-authorized streams (cleartext is not encrypted). No proxy, DRM bypass, or external website redirects. RTMP data source extension is configured; device playback remains unverified. Original eight channel settings copied from the web app, not newly verified; seven requested Taiwan candidate streams are bundled from Alan by explicit user request; their availability and authorization have not been established. Use only streams you are authorized to view. No access restrictions are bypassed. Optional local M3U file import for authorized streams; imported items are session-only. No test panel or custom URL entry. PiP and fullscreen are included; background audio outside PiP is not implemented. Build with Gradle 8.9 and JDK 17: from android/ run gradle :app:assembleDebug. APK output app/build/outputs/apk/debug/app-debug.apk. Historical APK workflow is no longer active. Build and device playback must be validated.
