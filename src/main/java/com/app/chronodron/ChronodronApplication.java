package com.app.chronodron;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ChronodronApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChronodronApplication.class, args);
	}

}
