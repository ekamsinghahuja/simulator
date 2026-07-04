package com.sensor.simulator.sensors;

import com.sensor.simulator.sensors.data.SensorData;
import com.sensor.simulator.sensors.data.SensorDataPublisher;
import com.sensor.simulator.sensors.data.SensorDataSubscriber;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public abstract class AbstractSensor
        implements Sensor, SensorDataPublisher {

    private final ScheduledExecutorService scheduler;

    private ScheduledFuture<?> task;

    protected final Random random =
            new Random();

    private final Map<String, SensorDataSubscriber> listeners =
            new HashMap<>();

    protected abstract Runnable getSensorDataProducer();

    public abstract SensorTypes getType();

    public AbstractSensor(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    @Override
    public void start() {
        if (task != null && !task.isCancelled()) return;
        task = scheduler.scheduleAtFixedRate(getSensorDataProducer(), 0, 1, TimeUnit.SECONDS);
    }

    @Override
    public void stop() {

        if (task != null) {
            task.cancel(false);
        }
    }

    @Override
    public void publish(
            SensorData data
    ) {

        for (
                SensorDataSubscriber listener
                : listeners.values()
        ) {

            listener.listen(data);

        }
    }

    @Override
    public void subscribe(
            String id,
            SensorDataSubscriber subscriber
    ) {

        listeners.put(
                id,
                subscriber
        );
    }

    public enum SensorTypes {

        HEART_RATE("heartRate"),
        TEMPERATURE("temperature"),
        SPO2("spo2");

        final String dataAcessKey;

        SensorTypes(
                String dataAcessKey
        ) {
            this.dataAcessKey =
                    dataAcessKey;
        }

        public String getKey() {
            return dataAcessKey;
        }
    }
}