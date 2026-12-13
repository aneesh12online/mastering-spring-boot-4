package com.aneesh.student;

import java.time.Duration;

import com.aneesh.student.config.GreetingService;
import com.aneesh.student.config.StudentProperties;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

class ProfileTest {

    @Nested
    @SpringBootTest
    class DefaultProfile {

        @Autowired
        GreetingService greetingService;

        @Autowired
        StudentProperties properties;

        @Test
        void usesTheDefaultGreeting() {
            assertThat(greetingService.greet("Ann")).isEqualTo("Hello, Ann!");
        }

        @Test
        void propertiesFallBackToDefaults() {
            assertThat(properties.apiName()).isEqualTo("Student Management API");
            assertThat(properties.maxPageSize()).isEqualTo(20);
            assertThat(properties.cacheTtl()).isEqualTo(Duration.ofMinutes(10));
        }
    }

    @Nested
    @SpringBootTest(properties = "student.cache-ttl=30s")
    @ActiveProfiles("dev")
    class DevProfile {

        @Autowired
        GreetingService greetingService;

        @Autowired
        StudentProperties properties;

        @Test
        void usesTheDevGreeting() {
            assertThat(greetingService.greet("Ann")).isEqualTo("[DEV] Hello, Ann!");
        }

        @Test
        void propertyOverridesAreBound() {
            assertThat(properties.cacheTtl()).isEqualTo(Duration.ofSeconds(30));
        }
    }
}
