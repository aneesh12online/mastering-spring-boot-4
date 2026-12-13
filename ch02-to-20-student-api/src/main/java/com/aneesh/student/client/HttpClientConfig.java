package com.aneesh.student.client;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration(proxyBeanMethods = false)
@ImportHttpServices(group = "jsonplaceholder", types = UserClient.class)
public class HttpClientConfig {
}
