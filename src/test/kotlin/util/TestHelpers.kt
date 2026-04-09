package util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.coroutines.CoroutineContext

/**
 * Minimal coroutine test scaffolding. Call [installTestMainDispatcher] in @BeforeEach and
 * [uninstallTestMainDispatcher] in @AfterEach when testing code that touches Dispatchers.Main.
 */
@OptIn(ExperimentalCoroutinesApi::class)
object TestDispatcherRule {
    private var dispatcher: CoroutineContext? = null

    fun installTestMainDispatcher() {
        val d = StandardTestDispatcher()
        dispatcher = d
        Dispatchers.setMain(d)
    }

    fun uninstallTestMainDispatcher() {
        Dispatchers.resetMain()
        dispatcher = null
    }
}
