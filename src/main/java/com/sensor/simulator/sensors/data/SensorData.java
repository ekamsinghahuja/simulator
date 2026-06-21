package com.sensor.simulator.sensors.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class SensorData {
    private static final ObjectMapper mapper = new ObjectMapper();
    private final Map<String, BigDecimal> data;

    public SensorData(String key, BigDecimal value) {
        this.data = new HashMap<>();
        this.data.put(key, value);
    }

    public Map<String, BigDecimal> getData() {
        return data;
    }

    @Override
    public String toString() {

        try {
            return mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}