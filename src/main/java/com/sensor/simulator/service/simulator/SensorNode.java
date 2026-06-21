package com.sensor.simulator.service.simulator;

import com.sensor.simulator.mqtt.MqttPublisher;
import com.sensor.simulator.sensors.HeartRateSensor;
import com.sensor.simulator.sensors.Sensor;
import com.sensor.simulator.sensors.SpO2Sensor;
import com.sensor.simulator.sensors.TemperatureSensor;
import com.sensor.simulator.sensors.data.SensorData;
import com.sensor.simulator.sensors.data.SensorDataSubscriber;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;

public class SensorNode implements SensorDataSubscriber {

    private final SensorDataSnapShot snapshot;

    private final List<Sensor> sensors;
    private final String id;
    private final MqttPublisher publisher;

    public SensorNode(MqttPublisher publisher,
                      ScheduledExecutorService scheduler) {
        this.publisher = publisher;
        this.id = UUID.randomUUID().toString();
        this.snapshot = new SensorDataSnapShot(id);
        this.sensors = List.of(
                new SpO2Sensor(getSensorId(),this, scheduler),
                new TemperatureSensor(getSensorId(), this, scheduler),
                new HeartRateSensor(getSensorId(), this, scheduler)
        );

    }

    public void start() {
        for (Sensor sensor: sensors) {
            sensor.start();
        }
    }

    public void stop() {
        for (Sensor sensor: sensors) {
            sensor.stop();
        }
    }

    public String getSensorId() {
        return id;
    }

    @Override
    public synchronized void listen(SensorData data) {
        snapshot.update(data);
        String payload = snapshot.toString();
        publisher.publish("sensor/" + id, payload);
    }
}
