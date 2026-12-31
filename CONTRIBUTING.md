# Contributing

## Local Setup

Kotlin Toolchain (`./kotlin` / `kotlin.bat`) downloads its own CLI distribution and JDK on first run, so no local Gradle or JDK install is required to build JVM or Web targets.

- Android builds use `ANDROID_HOME` (or let Kotlin Toolchain download required SDK packages).
- iOS builds require macOS and Xcode. Running `./kotlin build -m ios` generates `apps/ios/module.xcodeproj`.
- Formatting uses `ktfmt` `0.64` (`--kotlinlang-style`).
- For IntelliJ IDEA / Android Studio, install the KEFS (Kotlin External FIR Support) plugin so Metro compiler-generated declarations resolve in the editor.

## Codebase Layout

```text
.
├── kotlin / kotlin.bat                 # Kotlin Toolchain 0.15.0 wrappers
├── project.yaml                        # Module discovery globs
├── libs.versions.toml                  # Shared version catalog ([versions], [libraries])
├── templates/                          # Reusable *.module-template.yaml files
│   ├── kmp-common.module-template.yaml
│   ├── compose-lib.module-template.yaml
│   ├── metro.module-template.yaml
│   ├── feature-api.module-template.yaml
│   └── feature-impl.module-template.yaml
├── app-shell/                          # Root App composable, Metro AppGraph, Nav3 wiring, UI test
├── apps/
│   ├── android/                        # Android entrypoint, manifest, ProGuard, keystore example
│   ├── desktop/                        # JVM Compose desktop entrypoint
│   ├── ios/                            # SwiftUI host + MainViewController bridge
│   └── web/                            # Wasm ComposeViewport entrypoint + index.html
├── core/
│   ├── model/                          # Pure Kotlin models (UserSettings, ThemeMode)
│   ├── common/                         # AppScope, AppDispatchers, PlatformInfo expect/actual
│   ├── data/                           # SettingsRepository, DataStore Okio/Web factories, tests
│   ├── testing/                        # FakeSettingsRepository, TestAppDispatchers
│   ├── design-system/                  # Material 3 AppTheme + Android 12+ dynamic color
│   ├── ui/                             # Shared Compose UI components (SectionCard)
│   └── navigation/                     # AppRoute, AppNavigator, rememberAppNavigator
└── features/
    ├── home-api/                       # Public HomeRoute
    ├── home-impl/                      # HomeViewModel, HomeScreen, unit test
    ├── settings-api/                   # Public SettingsRoute
    └── settings-impl/                  # SettingsViewModel, SettingsScreen, unit test
```

## Workflow Commands

```bash
# Inspect resolved modules
./kotlin show modules

# Run JVM unit tests and headless Compose UI tests
./kotlin test -p jvm

# Build each app target
./kotlin build -m desktop
./kotlin build -m web
./kotlin build -m android
./kotlin build -m ios

# Run desktop app locally (supports Compose Hot Reload)
./kotlin run -m desktop

# Format all Kotlin files
find app-shell apps core features -name '*.kt' -print0 \
  | xargs -0 java -jar ktfmt.jar --kotlinlang-style

# Check formatting (same check as CI)
find app-shell apps core features -name '*.kt' -print0 \
  | xargs -0 java -jar ktfmt.jar --kotlinlang-style --dry-run --set-exit-if-changed
```

## Conventions

### Modules and Naming

- Module directories use `kebab-case`.
- Feature modules split into `features/<name>-api` (public `@Serializable` `AppRoute` keys only) and `features/<name>-impl` (ViewModels, screens, Metro bindings). Features may depend on `core/*` and other `*-api` modules, never on another feature's `*-impl`.
- Shared build settings live in `templates/*.module-template.yaml` and are applied via `apply:` in each `module.yaml`.
- External dependencies go in `libs.versions.toml` and are referenced as `$libs.<alias>`.

### Architecture

- DI uses Metro (`@Inject`, `@SingleIn(AppScope::class)`, `@ContributesBinding(AppScope::class)`). Prefer function-type providers (`() -> T`) over `Provider<T>` on graph interfaces.
- Navigation uses Navigation 3 Multiplatform. Register every new `AppRoute` subclass in `AppNavSerializersModule` inside `app-shell/src/.../App.kt` and add its `entry<Route>` in `AppRoot`.
- Tests use fakes from `core/testing` (`FakeSettingsRepository`, `TestAppDispatchers`) instead of mocking frameworks.
- When code takes a shortcut with a known limit, mark it with:
  `// shortcut: <the limit>, <when to upgrade>`

### Commits and Pull Requests

- Use Conventional Commits (`feat`, `fix`, `build`, `ci`, `docs`, `refactor`, `test`, `chore`).
- Keep commits atomic: one logical concern or module group per commit.
- Keep PRs scoped to their branch and purpose.

## Android Release Signing

1. Copy `apps/android/keystore.properties.example` to `apps/android/keystore.properties`.
2. Fill in `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`.
3. Enable `settings.android.signing: enabled` in `apps/android/module.yaml` for release builds.
4. Keep R8 / ProGuard rules in `apps/android/proguard-rules.pro`.
