package org.rancidcode.kafkadockerdemo.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Entity
@Table(name = "sensors")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    int id;

    @Column(name = "timestamp")
    Date timestamp;

    @Column(name = "temperature")
    String temperature;

    @Column(name = "humidity")
    String humidity;

    @Column(name = "heat_index")
    String heatIndex;

    @Column(name = "device_id")
    int deviceId;
}