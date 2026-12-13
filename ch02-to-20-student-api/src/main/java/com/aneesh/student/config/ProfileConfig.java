package com.aneesh.student.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
public class ProfileConfig {

    @Bean
    @Profile("dev")
    GreetingService devGreetingService() {
        return name -> "[DEV] Hello, " + name + "!";
    }

    @Bean
    @Profile("!dev")
    GreetingService defaultGreetingService() {
        return name -> "Hello, " + name + "!";
    }
}
