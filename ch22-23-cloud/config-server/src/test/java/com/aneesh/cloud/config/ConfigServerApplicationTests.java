package com.aneesh.cloud.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.config.enabled=false",
        "spring.config.import="})
class ConfigServerApplicationTests {

    @Test
    void contextLoads() {
    }
}
