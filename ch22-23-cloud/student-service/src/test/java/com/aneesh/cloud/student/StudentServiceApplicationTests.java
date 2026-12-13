package com.aneesh.cloud.student;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.config.enabled=false",
        "spring.config.import="})
class StudentServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
