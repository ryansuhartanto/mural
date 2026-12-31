Humans: [CONTRIBUTING.md](CONTRIBUTING.md). User-facing behavior is in the READMEs.

## Kotlin Toolchain `0.15.0` Invariants

- Module leaf directory names must be globally unique across `project.yaml`. Do not nest `features/<name>/api` and `features/<name>/impl`; keep flat `features/<name>-api` and `features/<name>-impl`.
- `libs.versions.toml` supports `[versions]` and `[libraries]` only. Do not add `[plugins]` or `[bundles]`.
- Enable kotlinx.serialization with `settings.kotlin.serialization: enabled` and `- $kotlin.serialization.json` in `dependencies` (`serialization: json` is deprecated).
- Compose Multiplatform `1.13.0` AAR metadata requires Android `compileSdk` `37.1`. Declare it as:
  ```yaml
  compileSdk:
    apiLevel: 37
    minorApiLevel: 1
  ```
- Compose Hot Reload is built into `settings.compose: enabled`. Do not add `experimental.hotReload: enabled`.
- `apps/ios/module.yaml` (`product: ios/app`) does not take a `settings.ios` block.

## DI, Data, and Navigation Invariants

- Metro `1.6.1` compiler plugin (`dev.zacsweers.metro.compiler`) and runtime are wired in `templates/metro.module-template.yaml`. Apply that template to any module declaring `@Inject`, `@ContributesBinding`, or `@DependencyGraph`.
- On `AppGraph`, declare provider properties with `() -> T` instead of `Provider<T>` to avoid Metro deprecation warnings.
- Android `AppGraph` must stay process-scoped in `apps/android/src/nexus/kekkon/app/AppApplication.kt` (registered in `AndroidManifest.xml`). Creating `OkioStorage` per Activity crashes DataStore's single-active-file check on recreation.
- `androidx.datastore:datastore-preferences` has no `wasmJs` variant in `1.3.0`. Keep `core/data` on `datastore-core` + `datastore-core-okio`, using `WebLocalStorage` on `wasmJs` (`WebStorage` and `WebStorageType` are file-private/internal).
- Every `@Serializable` `AppRoute` added to a `features/*-api` module must be registered under `polymorphic(NavKey::class)` in `AppNavSerializersModule` (`app-shell/src/nexus/kekkon/app/shell/App.kt`) so iOS and Wasm state saving works without reflection.

## Testing and Code Invariants

- `app-shell/module.yaml` must keep `$libs.kotlinx.coroutines.swing` in `test-dependencies@jvm` so `Dispatchers.Main` resolves during headless Skiko Compose UI tests.
- Use `androidx.compose.ui.test.v2.runComposeUiTest` in Compose UI tests (the v1 entrypoint is deprecated).
- Run `ktfmt` `0.64` (`--kotlinlang-style`) after editing `.kt` files; CI fails on formatting diffs.
- Mark intentional shortcuts with `// shortcut: <the limit>, <when to upgrade>`.
