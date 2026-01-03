package me.baknavy.integrationtestexp.persistence.mapper

import me.baknavy.integrationtestexp.persistence.entity.User
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Options
import org.apache.ibatis.annotations.Param
import org.apache.ibatis.annotations.Select

@Mapper
interface UserMapper {
    @Insert("""
        INSERT INTO user (
            name,
            email
        ) VALUES (
            #{user.name},
            #{user.email}
        )
    """)
    @Options(useGeneratedKeys = true, keyProperty = "user.id")
    fun createUser(@Param("user") user: User): Long


    @Select("SELECT * FROM user WHERE email = #{email}")
    fun findByEmail(@Param("email") email: String): User?

    @Select("SELECT COUNT(*) FROM user")
    fun count(): Long
}