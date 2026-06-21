package com.sensor.simulator.service.simulator;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.sensor.simulator.sensors.data.SensorData;

import java.math.BigDecimal;

import static com.sensor.simulator.sensors.AbstractSensor.SensorTypes.*;

public class SensorDataSnapShot {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    private final String Id;
    private BigDecimal temperature;
    private BigDecimal spo2;
    private BigDecimal heartRate;

    public SensorDataSnapShot(String Id) {
        this.Id = Id;
    }

    public void update(SensorData data) {

        if (data.getData().containsKey(TEMPERATURE.getKey()))
            temperature = data.getData().get(TEMPERATURE.getKey());

        if (data.getData().containsKey(SPO2.getKey()))
            spo2 = data.getData().get(SPO2.getKey());

        if (data.getData().containsKey(HEART_RATE.getKey()))
            heartRate = data.getData().get(HEART_RATE.getKey());
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public BigDecimal getSpo2() {
        return spo2;
    }

    public BigDecimal getHeartRate() {
        return heartRate;
    }

    public String getId() {
        return Id;
    }

    @Override
    public String toString() {
        try {
            return mapper.writeValueAsString(this);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}