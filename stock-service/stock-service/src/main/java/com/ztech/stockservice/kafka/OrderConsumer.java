package com.ztech.stockservice.kafka;

import com.ztech.basedomains.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    //log the event consumed from kafka topic
    private static final Logger _log = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(OrderEvent orderEvent) {
        _log.info("Order Event: {}", orderEvent);

        // TO DO: save event data in the database. Configure MySQL Database and perform CRUD operations
    }
}
