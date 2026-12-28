# Bluke

Turn your Android device into a completely wireless **Bluetooth HID keyboard, touchpad, and gamepad** for your PC, Mac, or Smart TV.

## Features

- Bluetooth HID keyboard with multiple layouts
- Touchpad mode with gestures (tap, drag, two-finger scroll)
- Gamepad mode with D-pad, face buttons, and mode switching
- Customizable keyboard themes, sound packs, and accent colors
- Quick-cycle connection modes
- Material You dynamic color + 20 accent presets + high-contrast option
- Onboarding flow with permission gating

## Requirements

- Android 8.0+ (API 26)
- Device must support Bluetooth HID Device profile (most phones/tablets)
- Bluetooth permissions: BLUETOOTH_CONNECT, BLUETOOTH_ADVERTISE, BLUETOOTH_SCAN (Android 12+), or ACCESS_FINE_LOCATION (Android 11 and below)

## Build

```bash
./gradlew :app:assembleDebug
```

Debug APK: `app/build/outputs/apk/debug/`.

## Project structure

- `app/src/main/java/dev/arnv/bluke/` — activities + core logic
- `app/src/main/java/dev/arnv/bluke/bluetooth/` — HID registration, connection coordination
- `app/src/main/java/dev/arnv/bluke/ui/` — Compose UI
- `app/src/main/java/dev/arnv/bluke/ui/theme/` — Material 3 theme
- `app/src/main/res/` — strings, drawables, adaptive icons

## License

Personal project.

