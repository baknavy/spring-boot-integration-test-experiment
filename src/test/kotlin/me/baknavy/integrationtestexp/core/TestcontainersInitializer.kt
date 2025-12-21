package me.baknavy.integrationtestexp.core

import org.springframework.boot.jdbc.DataSourceBuilder
import org.springframework.context.ApplicationContextInitializer
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.core.io.ClassPathResource
import org.springframework.core.io.Resource
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator
import org.springframework.test.context.support.TestPropertySourceUtils
import org.testcontainers.containers.MariaDBContainer
import org.testcontainers.utility.DockerImageName
import javax.sql.DataSource

class TestcontainersInitializer : ApplicationContextInitializer<ConfigurableApplicationContext> {

    override fun initialize(applicationContext: ConfigurableApplicationContext) {
        val jdbcUrl = MARIADB_CONTAINER.jdbcUrl
        val username = MARIADB_CONTAINER.username
        val password = MARIADB_CONTAINER.password

        TestPropertySourceUtils.addInlinedPropertiesToEnvironment(
            applicationContext,
            "spring.datasource.url=$jdbcUrl",
            "spring.datasource.username=$username",
            "spring.datasource.password=$password",
            "spring.datasource.driver-class-name=${MARIADB_CONTAINER.driverClassName}",
        )
        val dataSource = createDataSource(jdbcUrl, username, password)

        initializeSchema(dataSource)
    }
    private fun createDataSource(url: String, username: String, password: String): DataSource {
        return DataSourceBuilder.create()
            .url(url)
            .username(username)
            .password(password)
            .driverClassName("org.mariadb.jdbc.Driver")
            .build()
    }

    private fun initializeSchema(dataSource: DataSource) {
        executeScripts(dataSource, ClassPathResource("sql/schema.sql"))
    }

    private fun executeScripts(dataSource: DataSource, resource: Resource) {
        val populator = ResourceDatabasePopulator(resource)
        populator.execute(dataSource)
    }

    companion object {
        val MARIADB_CONTAINER = MariaDBContainer<Nothing?>(DockerImageName.parse("mariadb:10.6")).apply {
            withDatabaseName("foodpang")
            withUsername("foodpang")
            withPassword("password")
            start()
        }
    }
}
