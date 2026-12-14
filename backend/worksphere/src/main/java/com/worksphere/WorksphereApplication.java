package com.worksphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {
    DataSourceAutoConfiguration.class
})
public class WorksphereApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorksphereApplication.class, args);
		System.out.println("I am Starting Worksphere Application...");
	}

}
