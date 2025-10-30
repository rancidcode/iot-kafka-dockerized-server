package org.rancidcode.kafkadockerdemo.service.messaging;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.rancidcode.kafkadockerdemo.configuration.props.MessagingProps;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class KafkaProducerService {

    MessagingProps messagingProps;
    KafkaTemplate kafkaTemplate;

    public void send(String message) {
        String topic = messagingProps.getTopic();
        kafkaTemplate.send(topic, message);
        log.info("Sent message :\"" + message + "\" to " + topic);
    }
}