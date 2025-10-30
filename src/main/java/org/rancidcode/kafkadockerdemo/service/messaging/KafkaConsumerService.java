package org.rancidcode.kafkadockerdemo.service.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.rancidcode.kafkadockerdemo.entity.Sensor;
import org.rancidcode.kafkadockerdemo.service.sensor.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class KafkaConsumerService {

    @Autowired
    SensorService sensorService;

    @KafkaListener(topics = "${messaging.topic}", groupId = "spring-boot")
    public void processMessage(String message,
                               @Header(KafkaHeaders.RECEIVED_TOPIC) List topics,
                               @Header(KafkaHeaders.OFFSET) List offsets) {
        //log.info("Offset: {} Message: {}", offsets.get(0), message);
        log.info("Pushed : {}", getSensor(message));
    }

    public Sensor getSensor(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode objectNode = null;
        try {
            objectNode = (ObjectNode) objectMapper.readTree(message);
            objectNode.putPOJO("timestamp", parseDate(objectNode.get("timestamp").asText()));
            Sensor sensorData = objectMapper.convertValue(objectNode, Sensor.class);
            return sensorService.save(sensorData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Date parseDate(String dateInString) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        Date date = formatter.parse(dateInString);
        return date;
    }
}