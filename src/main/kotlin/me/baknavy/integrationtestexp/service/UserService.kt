package me.baknavy.integrationtestexp.service

import me.baknavy.integrationtestexp.entity.user.User
import me.baknavy.integrationtestexp.entity.user.UserMapper
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userMapper: UserMapper
) {

    fun register(
        user: User
    ){
        userMapper.createUser(user)
    }

    fun findByEmail(email: String): User? {
        return userMapper.findByEmail(email)
    }
}