package org.rancidcode.kafkadockerdemo.repository;

import org.rancidcode.kafkadockerdemo.entity.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SensorRepository extends JpaRepository<Sensor, Integer> {
    @Query(value = "select * from sensors where timestamp >= coalesce(:startDate,'1900-01-01') and timestamp <= coalesce(:endDate,'9999-12-31')", nativeQuery = true)
    List<Sensor> findByTimestampBetween(String startDate, String endDate);

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE sensors", nativeQuery = true)
    void truncate();
}