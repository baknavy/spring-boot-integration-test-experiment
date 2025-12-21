package me.baknavy.integrationtestexp.entity.user

import org.apache.ibatis.annotations.*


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
    fun createUser(@Param("user") user: User)


    @Select("SELECT * FROM user WHERE email = #{email}")
    fun findByEmail(@Param("email") email: String): User?
}