package me.baknavy.integrationtestexp.service

import me.baknavy.integrationtestexp.core.IntegrationTest
import me.baknavy.integrationtestexp.persistence.entity.User
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Import
import org.springframework.core.task.SyncTaskExecutor
import org.springframework.scheduling.annotation.AsyncConfigurer
import org.springframework.transaction.annotation.Transactional
import java.util.concurrent.Executor

@Transactional
@Import(TxRollbackTest5.SyncAsyncConfig::class)
class TxRollbackTest5: IntegrationTest() {

    @Autowired
    private lateinit var userService: UserService

    @TestConfiguration
    class SyncAsyncConfig : AsyncConfigurer {
        override fun getAsyncExecutor(): Executor =
            SyncTaskExecutor()
    }

    @Test
    @Order(1)
    fun `user 가 동기로 저장된다`() {
        val name = "test"
        val email = "test@gmail.com"

        println("1thread = ${Thread.currentThread().name}")
        val result = userService.asyncRegister(User(name, email))

        assertThat(result.get()).isEqualTo(1)
    }

    @Test
    @Order(2)
    fun `롤백 검증`() {
        val count = userService.count()
        println("DB에서 사라지지 않은 데이터: $count")

        assertThat(count).isEqualTo(0)
    }

}