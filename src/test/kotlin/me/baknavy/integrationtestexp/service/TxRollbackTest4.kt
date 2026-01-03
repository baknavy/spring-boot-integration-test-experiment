package me.baknavy.integrationtestexp.service

import me.baknavy.integrationtestexp.core.IntegrationTest
import me.baknavy.integrationtestexp.persistence.entity.User
import me.baknavy.integrationtestexp.event.UserRegisteredEvent
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.ApplicationEventPublisher
import org.springframework.transaction.annotation.Transactional

@Transactional
class TxRollbackTest4: IntegrationTest() {

    @Autowired
    private lateinit var userService: UserService

    @Autowired
    private lateinit var publisher: ApplicationEventPublisher

    @Test
    fun `테스트 트랜잭션에서는 AFTER_COMMIT 이벤트가 실행되지 않는다`() {
        val name = "test"
        val email = "test@gmail.com"

        publisher.publishEvent(UserRegisteredEvent(User(name, email)))

        // then
        val count = userService.count()
        assertThat(count).isEqualTo(0)
    }
}