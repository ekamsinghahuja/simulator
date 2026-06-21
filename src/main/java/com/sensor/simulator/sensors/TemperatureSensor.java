package com.sensor.simulator.sensors;

import com.sensor.simulator.sensors.data.SensorData;
import com.sensor.simulator.sensors.data.SensorDataSubscriber;

import java.math.BigDecimal;
import java.util.concurrent.ScheduledExecutorService;


public class TemperatureSensor extends AbstractSensor {

    public TemperatureSensor(String subId, SensorDataSubscriber sub, ScheduledExecutorService scheduler) {
        super(scheduler);
        subscribe(subId, sub);
    }

    @Override
    protected Runnable getSensorDataProducer() {
        return () -> {
            double temperature = 20 + (15 * random.nextDouble());
            SensorData data = new SensorData(getType().getKey(), BigDecimal.valueOf(temperature));
            publish(data);
        };
    }

    @Override
    public SensorTypes getType() {
        return SensorTypes.TEMPERATURE;
    }
}