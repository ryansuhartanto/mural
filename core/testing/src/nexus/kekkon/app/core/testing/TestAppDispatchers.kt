package nexus.kekkon.app.core.testing

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import nexus.kekkon.app.core.common.AppDispatchers

class TestAppDispatchers(private val dispatcher: TestDispatcher = StandardTestDispatcher()) :
    AppDispatchers {
    override val main: CoroutineDispatcher = dispatcher
    override val default: CoroutineDispatcher = dispatcher
    override val io: CoroutineDispatcher = dispatcher
}
