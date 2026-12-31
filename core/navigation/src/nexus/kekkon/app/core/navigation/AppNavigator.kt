package nexus.kekkon.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule

/** Marker interface for all top-level and detail destinations registered with Navigation 3. */
interface AppRoute : NavKey

@Stable
class AppNavigator(val backStack: NavBackStack<NavKey>) {
    val canGoBack: Boolean
        get() = backStack.size > 1

    fun navigate(route: AppRoute) {
        if (backStack.lastOrNull() != route) {
            backStack.add(route)
        }
    }

    fun goBack(): Boolean {
        if (backStack.size <= 1) return false
        backStack.removeLastOrNull()
        return true
    }
}

@Composable
fun rememberAppNavigator(
    startRoute: AppRoute,
    serializersModule: SerializersModule,
): AppNavigator {
    val configuration =
        remember(serializersModule) {
            SavedStateConfiguration { this.serializersModule = serializersModule }
        }
    val backStack = rememberNavBackStack(configuration, startRoute)
    return remember(backStack) { AppNavigator(backStack) }
}
