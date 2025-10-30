package org.rancidcode.kafkadockerdemo.controller;

import lombok.extern.slf4j.Slf4j;
import org.rancidcode.kafkadockerdemo.entity.Sensor;
import org.rancidcode.kafkadockerdemo.service.sensor.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class SensorRestController {

    @Autowired
    SensorService sensorService;

    @GetMapping("/clearData")
    public void clearData() {
        sensorService.clearData();
    }

    @GetMapping("/getData")
    public List<Sensor> getData(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        if (startDate != null || endDate != null)
            return sensorService.getByTime(startDate, endDate);
        else
            return sensorService.getAllData();

    }
}