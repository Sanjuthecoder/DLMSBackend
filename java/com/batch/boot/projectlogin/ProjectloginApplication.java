package com.batch.boot.projectlogin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
		"com.batch.boot.projectlogin.controllers",
		"com.batch.boot.projectlogin.services",
		"com.batch.boot.projectlogin.dao"
})
@EntityScan(basePackages = {
		"com.batch.boot.projectlogin.entity"
})
@EnableJpaRepositories(basePackages = { "com.batch.boot.projectlogin.repository" })
public class ProjectloginApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectloginApplication.class, args);
	}

}
