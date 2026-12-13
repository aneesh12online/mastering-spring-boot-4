package com.aneesh.messaging.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(StudentEventConsumer.class);

    @RetryableTopic(attempts = "3", backOff = @BackOff(delay = 1000, multiplier = 2.0))
    @KafkaListener(topics = KafkaTopicConfig.STUDENT_TOPIC, groupId = "student-group")
    public void consume(StudentEvent event) {
        log.info("Received {} event for student {}", event.type(), event.studentId());
    }

    @DltHandler
    public void handleFailed(StudentEvent event) {
        log.error("Giving up on event for student {}", event.studentId());
    }
}
