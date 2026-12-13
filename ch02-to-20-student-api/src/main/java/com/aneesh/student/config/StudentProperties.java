package com.aneesh.student.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "student")
public record StudentProperties(
        @DefaultValue("Student Management API") String apiName,
        @DefaultValue("20") int maxPageSize,
        @DefaultValue("10m") Duration cacheTtl) {
}
