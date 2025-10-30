package org.rancidcode.kafkadockerdemo.service.messaging;

import com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import jakarta.annotation.PostConstruct;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.rancidcode.kafkadockerdemo.configuration.props.MessagingProps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class MqttSubscriberService {
    Mqtt5AsyncClient mqttClient;
    MessagingProps messagingProps;

    @Autowired
    KafkaProducerService kafkaProducerService;

    @PostConstruct
    public void init() {
        mqttClient.connectWith().send()
                .whenComplete((connAck, throwable) -> {
                    if (throwable != null) {
                        System.err.println("MQTT connection failed : " + throwable.getMessage());
                    } else {
                        System.out.println("MQTT subscriber connected");
                        subscribeToTopic();
                    }
                });
    }

    private void subscribeToTopic() {
        mqttClient.subscribeWith()
                .topicFilter(messagingProps.getTopic())
                .callback(this::onMessageReceived)
                .send()
                .whenComplete((subAck, subThrowable) -> {
                    if (subThrowable != null) {
                        System.err.println("MQTT subscriber failed : " + subThrowable.getMessage());
                    } else {
                        System.out.println("MQTT subscriber success");
                    }
                });
    }

    private void onMessageReceived(Mqtt5Publish publish) {
        String payload = new String(publish.getPayloadAsBytes(), StandardCharsets.UTF_8);
        kafkaProducerService.send(payload);
    }
}
