package org.rancidcode.kafkadockerdemo.configuration.mqtt;

import com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.rancidcode.kafkadockerdemo.configuration.props.MessagingProps;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MqttConfiguration {

    MessagingProps messagingProps;

    @Bean
    public Mqtt5AsyncClient mqtt5Client() {
        return Mqtt5Client.builder()
                .identifier(UUID.randomUUID().toString())
                .serverHost(messagingProps.getBroker())
                .serverPort(messagingProps.getPort())
                .buildAsync();
    }
}