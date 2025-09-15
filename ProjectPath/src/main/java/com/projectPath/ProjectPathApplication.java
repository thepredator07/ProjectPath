package com.projectPath;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ProjectPathApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectPathApplication.class, args);
        System.out.println("DB URL: " + System.getProperty("spring.datasource.url"));
        System.out.println(TimeZone.getDefault().getID());

    }

}
