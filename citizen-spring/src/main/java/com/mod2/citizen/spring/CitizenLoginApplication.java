package com.mod2.citizen.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CitizenLoginApplication {

    public static void main(String[] args) {
        SpringApplication.run(CitizenLoginApplication.class, args);
    }
}
