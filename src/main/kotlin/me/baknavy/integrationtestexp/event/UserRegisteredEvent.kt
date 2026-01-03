package me.baknavy.integrationtestexp.event

import me.baknavy.integrationtestexp.persistence.entity.User

data class UserRegisteredEvent(val user: User) {
}