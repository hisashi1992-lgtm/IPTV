# IPTV Mobile Web App · Matte Glass UI v1

Scope: webapp/ only. Apple/macOS-inspired, not an official Apple design system.

## Design tokens
| Token | Value |
|---|---|
| Background | layered charcoal/slate radial gradients |
| Panel | translucent slate with subtle light gradient |
| Blur | 28px, saturation 118%; opaque fallback |
| Text | #f5f7fc |
| Secondary text | #bdc8d8 |
| Accent | #b2dcff |
| Edge | rgba(229,240,255,.17) |
| Compact radius | 12px |
| Control radius | 16px |
| Card / video radius | 22px desktop, 20px mobile |
| Panel radius | 30px desktop, 26px mobile |
| Touch targets | at least 44px for standard buttons |
| Font | system UI / SF-style stack |

## Components
- Player and channel-list panels: frosted matte glass, subtle edge and restrained shadow.
- Controls, channel rows, filters and inputs: shared matte surfaces; pressed scale 0.975.
- Selected filters and channels: restrained ice-blue ring and 7s animated border beam; no idle beam.
- Program guide: glass dialog and blurred backdrop.
- Accessibility: keyboard focus outline, reduced-motion mode, opaque fallback if backdrop-filter unavailable.
- Responsive: safe-area padding; wrapping control labels; landscape video stays edge-to-edge black; cinema and pocket modes preserve black media surfaces.

## Implementation
The token definitions and final CSS layer are in index.html, following the previous styles. Existing HTML body and playback scripts are unchanged. This specification applies only to the Web App, not the TVB Multi Line player or F1 Race Centre. Standard video controls remain browser-native.

## Verification
Source-level verification only: body and scripts unchanged. GitHub Pages deployment, mobile rendering, contrast measurements and streaming behavior still require browser/device testing.
