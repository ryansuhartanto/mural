package nexus.kekkon.app.core.common

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

// shortcut: wasmJs has no Dispatchers.IO thread pool, upgrade if Kotlin/Wasm adds worker IO
// dispatchers
internal actual val platformIoDispatcher: CoroutineDispatcher = Dispatchers.Default

actual val currentPlatformName: String = "Web (Wasm)"
