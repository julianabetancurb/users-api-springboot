package com.example.users.Services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class JulsListener {

    public static final Logger log = LoggerFactory.getLogger(JulsListener.class);

    @KafkaListener(topics = "devs4j-topic", groupId = "devs4jGroup")
public void listen(String message) {
log.info("Mensaje: {}", message);
}
}
