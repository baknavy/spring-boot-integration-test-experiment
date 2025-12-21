package me.baknavy.integrationtestexp.core

import org.junit.jupiter.api.AfterEach
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ContextConfiguration

@SpringBootTest(
    classes = [TestContainerConfig::class]
)
@ContextConfiguration(initializers = [TestcontainersInitializer::class])
class IntegrationTest : TestBase() {

    @AfterEach
    fun init() {
    }

}
