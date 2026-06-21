package com.sensor.simulator.service.simulator;

import com.sensor.simulator.mqtt.MqttPublisher;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;

@Service
public class SimulatorService {

    private final Map<String, SensorNode> sensors = new ConcurrentHashMap<>();
    private final MqttPublisher publisher;
    private final ScheduledExecutorService scheduler;

    public SimulatorService(MqttPublisher publisher,
                            ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
        this.publisher = publisher;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void init() {
        for (int i = 0; i < 3000; i++) {
            createSensorNode();
        }
        start();
        System.out.println("Started 3000 nodes");
    }

    public String createSensorNode() {
        SensorNode node = new SensorNode(publisher, scheduler);
        sensors.put(node.getSensorId(), node);
        return node.getSensorId();
    }

    public void start() {
        sensors.values().forEach(SensorNode::start);
    }

    public void stop() {
        sensors.values().forEach(SensorNode::stop);
    }
}