package me.baknavy.integrationtestexp.service

import me.baknavy.integrationtestexp.core.IntegrationTest
import me.baknavy.integrationtestexp.persistence.entity.User
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.transaction.annotation.Transactional

@Transactional
class TxRollbackTest2: IntegrationTest() {

    @Autowired
    private lateinit var userService: UserService

    @Test
    @Order(1)
    fun `user 가 비동기로 저장된다`() {
        val name = "test"
        val email = "test@gmail.com"
        val result = userService.asyncRegister(User(name, email))

        assertThat(result.get()).isEqualTo(1)
    }

    @Test
    @Order(2)
    fun `비동기 트랜잭션은 테스트 롤백의 영향을 받지 않는다`() {
        val count = userService.count()
        println("DB에서 사라지지 않은 데이터: $count")

        assertThat(count).isEqualTo(1)
    }
}