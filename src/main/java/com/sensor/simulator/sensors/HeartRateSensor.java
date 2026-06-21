package com.sensor.simulator.sensors;

import com.sensor.simulator.sensors.data.SensorData;
import com.sensor.simulator.sensors.data.SensorDataSubscriber;

import java.math.BigDecimal;
import java.util.concurrent.ScheduledExecutorService;


public class HeartRateSensor extends AbstractSensor {

    public HeartRateSensor(String subId, SensorDataSubscriber sub, ScheduledExecutorService scheduler) {
        super(scheduler);
        subscribe(subId, sub);
    }

    protected Runnable getSensorDataProducer() {
        return () -> {
            int heartRate = 60 + random.nextInt(41);
            SensorData data = new SensorData(getType().getKey(), BigDecimal.valueOf(heartRate));
            publish(data);
        };
    }

    @Override
    public SensorTypes getType() {
        return SensorTypes.HEART_RATE;
    }
}
