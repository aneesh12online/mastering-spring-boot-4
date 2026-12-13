package com.aneesh.messaging.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration(proxyBeanMethods = false)
public class KafkaTopicConfig {

    public static final String STUDENT_TOPIC = "student-events";

    @Bean
    NewTopic studentTopic() {
        return TopicBuilder.name(STUDENT_TOPIC).partitions(3).replicas(1).build();
    }
}
