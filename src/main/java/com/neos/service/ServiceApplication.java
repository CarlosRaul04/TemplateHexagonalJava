package com.neos.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(ServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ServiceApplication.class, args);
        logger.info("MICROSERVICE STARTED SUCCESSFULLY");
        // logger.info("Swagger UI available at:
        // http://localhost:8080/swagger-ui/index.html");
    }
}