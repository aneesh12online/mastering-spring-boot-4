package com.aneesh.messaging.rabbit;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class RabbitConfig {

    public static final String EXCHANGE = "student.exchange";
    public static final String QUEUE = "student.queue";
    public static final String ROUTING_KEY = "student.created";

    @Bean
    TopicExchange studentExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    Queue studentQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }

    @Bean
    Binding studentBinding(Queue studentQueue, TopicExchange studentExchange) {
        return BindingBuilder.bind(studentQueue).to(studentExchange).with("student.*");
    }

    @Bean
    MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
