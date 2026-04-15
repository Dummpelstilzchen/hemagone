package com.example.hemagone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableJpaRepositories (basePackages = "com.example.hemagone.repositories")
public class HemagoneApplication {

	public static void main(String[] args) {
		SpringApplication.run(HemagoneApplication.class, args);
	}


}
