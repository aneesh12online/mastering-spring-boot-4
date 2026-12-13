package com.aneesh.cloud.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.config.enabled=false",
        "spring.config.import="})
class ApiGatewayApplicationTests {

    @Test
    void contextLoads() {
    }
}
