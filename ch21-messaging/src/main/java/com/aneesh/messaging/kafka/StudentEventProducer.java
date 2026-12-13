package com.aneesh.messaging.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StudentEventProducer {

    private final KafkaTemplate<String, StudentEvent> kafkaTemplate;

    public StudentEventProducer(KafkaTemplate<String, StudentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(StudentEvent event) {
        kafkaTemplate.send(KafkaTopicConfig.STUDENT_TOPIC,
                String.valueOf(event.studentId()), event);
    }
}
