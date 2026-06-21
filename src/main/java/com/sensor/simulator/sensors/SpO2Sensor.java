package com.sensor.simulator.sensors;

import com.sensor.simulator.sensors.data.SensorData;
import com.sensor.simulator.sensors.data.SensorDataSubscriber;

import java.math.BigDecimal;
import java.util.concurrent.ScheduledExecutorService;

public class SpO2Sensor extends AbstractSensor {

    public SpO2Sensor(String subId, SensorDataSubscriber sub, ScheduledExecutorService scheduler) {
        super(scheduler);
        subscribe(subId, sub);
    }

    @Override
    protected Runnable getSensorDataProducer() {
        return () -> {
            int spo2 = 95 + random.nextInt(6);
            SensorData data = new SensorData(getType().getKey(), BigDecimal.valueOf(spo2));
            publish(data);
        };
    }

    @Override
    public SensorTypes getType() {
        return SensorTypes.SPO2;
    }
}