# kmp-template

[![CI](https://github.com/kekkon-nexus/kmp-template/actions/workflows/ci.yml/badge.svg)](https://github.com/kekkon-nexus/kmp-template/actions/workflows/ci.yml)
[![License: Apache-2.0 OR MIT](https://img.shields.io/badge/license-Apache--2.0%20OR%20MIT-blue.svg)](#license)

Compose Multiplatform template built with Kotlin Toolchain (`0.15.0`) and no Gradle. Targets Android, Desktop (JVM), iOS, and Web (Wasm) from one shared Compose codebase.

> [!CAUTION]
> Kotlin Toolchain `0.15.0` is Alpha. Schema keys, CLI flags, and IDE integration can break between releases. Pin updates intentionally and verify all targets in CI before bumping `./kotlin`.

## Stack

- Build: Kotlin Toolchain `0.15.0` (Kotlin `2.5.0`, Compose Multiplatform `1.13.0`, Compose Hot Reload `1.3.0`)
- DI: Metro `1.6.1` compile-time KMP dependency injection
- Navigation: Navigation 3 Multiplatform (`1.1.2`) with typed `@Serializable` routes
- Persistence: DataStore `1.3.0` (`OkioStorage` on Android, Desktop, and iOS; `WebLocalStorage` on Web)
- UI: Material 3 with Android 12+ dynamic color and a shared fallback palette
- Testing: `kotlin.test`, `kotlinx-coroutines-test`, Turbine, Compose UI tests, and fakes in `core/testing`
- Formatting: `ktfmt` `0.64` (`--kotlinlang-style`)

## Prerequisites

- macOS with Xcode is only required for building `apps/ios`
- Android SDK (`ANDROID_HOME`) for `apps/android` (Kotlin Toolchain downloads missing SDK platforms automatically)
- Optional IDE support for Metro generated declarations: install the [Kotlin External FIR Support (KEFS)](https://plugins.jetbrains.com/plugin/24093-kotlin-external-fir-support) plugin in IntelliJ IDEA / Android Studio

## Getting Started

Clone the template and run a target directly with the `./kotlin` wrapper:

```bash
git clone https://github.com/kekkon-nexus/kmp-template.git
cd kmp-template

# Desktop app
./kotlin run -m desktop

# Build targets
./kotlin build -m desktop
./kotlin build -m android
./kotlin build -m web
./kotlin build -m ios      # macOS only

# Run JVM unit and Compose UI tests
./kotlin test -p jvm
```

For Android release signing, copy `apps/android/keystore.properties.example` to `apps/android/keystore.properties` and fill in your keystore credentials. `keystore.properties` is gitignored.

On iOS, Kotlin Toolchain generates `apps/ios/module.xcodeproj` on the first macOS build from `apps/ios/module.yaml` and `apps/ios/src/App.swift`.

## Rename Checklist

The template ships under package `nexus.kekkon.app` and app name `KMP Template`. After creating a repo from this template:

1. Search and replace `nexus.kekkon.app` across `apps/`, `app-shell/`, `core/`, `features/`, and `apps/android/proguard-rules.pro`.
2. Move package directories under `src/` and `test/` to match the new package path.
3. Update `applicationId`, `versionCode`, and `versionName` in `apps/android/module.yaml`.
4. Update `android:label` in `apps/android/src/AndroidManifest.xml`, window title in `apps/desktop/src/.../Main.kt`, `<title>` in `apps/web/resources/index.html`, and `appDirName` in `core/data/src@jvm/.../SettingsDataStore.jvm.kt`.
5. Update `KmpTemplateApp` in `apps/ios/src/App.swift` and the repo badge URLs in `README.md`.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for codebase layout, commands, and conventions.

## License

Dual-licensed under [Apache-2.0](LICENSE-APACHE) or [MIT](LICENSE-MIT), at your option.
