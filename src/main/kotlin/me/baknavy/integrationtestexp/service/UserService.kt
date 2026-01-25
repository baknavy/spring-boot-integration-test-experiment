package me.baknavy.integrationtestexp.service

import me.baknavy.integrationtestexp.persistence.entity.User
import me.baknavy.integrationtestexp.persistence.mapper.UserMapper
import me.baknavy.integrationtestexp.event.UserRegisteredEvent
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import org.springframework.transaction.event.TransactionPhase
import org.springframework.transaction.event.TransactionalEventListener
import java.util.concurrent.CompletableFuture

@Service
class UserService(
    private val userMapper: UserMapper
) {

    fun register(
        user: User
    ): Long {
        return userMapper.createUser(user)
    }

//    @Async
//    fun asyncRegister(
//        user: User
//    ): CompletableFuture<Long> {
//        println("2thread = ${Thread.currentThread().name}")
//        return CompletableFuture.supplyAsync {
//            println("3thread = ${Thread.currentThread().name}")
//            userMapper.createUser(user)
//        }
//    }

    @Async
    fun asyncRegister(user: User): CompletableFuture<Long> {
        return CompletableFuture.completedFuture(register(user))
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    fun registerNew(
        user: User
    ): Long {
        return userMapper.createUser(user)
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    fun registerAfter(
        event: UserRegisteredEvent
    ): Long {
        return userMapper.createUser(event.user)
    }

    fun findByEmail(email: String): User? {
        return userMapper.findByEmail(email)
    }

    fun count(): Long {
        return userMapper.count()
    }
}