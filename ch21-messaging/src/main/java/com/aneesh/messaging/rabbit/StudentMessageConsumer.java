package com.aneesh.messaging.rabbit;

import com.aneesh.messaging.kafka.StudentEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class StudentMessageConsumer {

    private static final Logger log = LoggerFactory.getLogger(StudentMessageConsumer.class);

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void receive(StudentEvent event) {
        log.info("RabbitMQ received {} for student {}", event.type(), event.studentId());
    }
}
