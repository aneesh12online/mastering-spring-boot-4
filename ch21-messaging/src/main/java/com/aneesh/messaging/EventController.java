package com.aneesh.messaging;

import com.aneesh.messaging.kafka.StudentEvent;
import com.aneesh.messaging.kafka.StudentEventProducer;
import com.aneesh.messaging.rabbit.StudentMessageProducer;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {

    private final StudentEventProducer kafkaProducer;
    private final StudentMessageProducer rabbitProducer;

    public EventController(StudentEventProducer kafkaProducer,
                           StudentMessageProducer rabbitProducer) {
        this.kafkaProducer = kafkaProducer;
        this.rabbitProducer = rabbitProducer;
    }

    @PostMapping("/kafka")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void sendToKafka(@RequestBody StudentEvent event) {
        kafkaProducer.publish(event);
    }

    @PostMapping("/rabbit")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void sendToRabbit(@RequestBody StudentEvent event) {
        rabbitProducer.send(event);
    }
}
