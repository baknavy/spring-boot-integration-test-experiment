package me.baknavy.integrationtestexp.core

import org.springframework.boot.jdbc.DataSourceBuilder
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Primary
import javax.sql.DataSource


@TestConfiguration
class TestContainerConfig {

    @Bean
    @Primary
    fun testDataSource(): DataSource {
        return DataSourceBuilder.create()
            .url(TestcontainersInitializer.MARIADB_CONTAINER.jdbcUrl)
            .driverClassName(TestcontainersInitializer.MARIADB_CONTAINER.driverClassName)
            .username(TestcontainersInitializer.MARIADB_CONTAINER.username)
            .password(TestcontainersInitializer.MARIADB_CONTAINER.password)
            .build()
    }

}
