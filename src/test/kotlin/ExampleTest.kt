import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import data.model.ExampleItem
import data.repository.ExampleRepository

class ExampleTest {

    @Test
    fun `mockk + coroutines + kotest wiring works`() = runTest {
        val repo = mockk<ExampleRepository>()
        val fake = listOf(ExampleItem(id = 1, name = "alpha"))
        coEvery { repo.getItems() } returns fake

        val result = repo.getItems()

        result shouldBe fake
    }
}
