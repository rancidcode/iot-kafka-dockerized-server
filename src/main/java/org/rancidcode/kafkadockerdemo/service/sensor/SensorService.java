package org.rancidcode.kafkadockerdemo.service.sensor;

import org.rancidcode.kafkadockerdemo.repository.SensorRepository;
import org.rancidcode.kafkadockerdemo.entity.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public List<Sensor> getAllData() {
        return sensorRepository.findAll();
    }

    public List<Sensor> getByTime(String startTime,String endTime) {
        return sensorRepository.findByTimestampBetween(startTime, endTime);
    }

    //@Transactional -not necessary
    public Sensor save(Sensor sensor) {
        return sensorRepository.save(sensor);
    }

    //@Transactional -not necessary
    public void clearData()
    {
        sensorRepository.truncate();
    }
}
