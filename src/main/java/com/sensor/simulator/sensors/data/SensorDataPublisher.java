package com.sensor.simulator.sensors.data;

public interface SensorDataPublisher {
    void publish(SensorData data);
    void subscribe(String id, SensorDataSubscriber subscriber);
}
