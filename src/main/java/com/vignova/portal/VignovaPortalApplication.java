package com.vignova.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VignovaPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(VignovaPortalApplication.class, args);
    }
}
