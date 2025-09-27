package com.neos.pms.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.neos.pms.infrastructure.adapter.out.mysql.MysqlUserAdapter;
import com.neos.pms.infrastructure.adapter.out.postgres.PostgresUserAdapter;
import com.neos.pms.application.port.out.UserPort;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class AdapterConfig {

  @Value("${app.database}")
  private String dbType;

  @Value("${spring.datasource.username}")
  private String username;

  @Value("${spring.datasource.password}")
  private String password;

  @Bean
  public DataSource dataSource() {
    String jdbcUrl;
    String driverClassName;

    switch (dbType.toLowerCase()) {
      case "postgres" -> {
        jdbcUrl = "jdbc:postgresql://db_postgres:5432/neos_users";
        driverClassName = "org.postgresql.Driver";
      }
      case "mysql" -> {
        jdbcUrl = "jdbc:mysql://db_mysql:3306/neos_users?allowPublicKeyRetrieval=true&useSSL=false";
        driverClassName = "com.mysql.cj.jdbc.Driver";
      }
      default -> throw new IllegalArgumentException("Base de datos no soportada: " + dbType);
    }

    System.out.println("🔹 Conectando a: " + jdbcUrl);

    return DataSourceBuilder.create()
        .type(HikariDataSource.class)
        .url(jdbcUrl)
        .driverClassName(driverClassName)
        .username(username)
        .password(password)
        .build();
  }

  @Bean
  public UserPort userPort(PostgresUserAdapter postgresAdapter,
      MysqlUserAdapter mysqlAdapter) {
    System.out.println("🔹 Usando adaptador: " + dbType);
    return switch (dbType.toLowerCase()) {
      case "postgres" -> postgresAdapter;
      case "mysql" -> mysqlAdapter;
      default -> throw new IllegalArgumentException("Base de datos no soportada: " + dbType);
    };
  }
}