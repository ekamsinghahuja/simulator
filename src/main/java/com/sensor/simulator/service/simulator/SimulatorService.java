package com.sensor.simulator.service.simulator;

import com.sensor.simulator.mqtt.MqttPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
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

    public String createSensorNode() {
        SensorNode node = new SensorNode(publisher, scheduler);
        sensors.put(node.getNodeId(), node);
        return node.getNodeId();
    }

    public List<String> createNodes(int count) {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            ids.add(createSensorNode());
        }

        return ids;
    }

    public void startAll() {
        sensors.values().forEach(SensorNode::start);
    }

    public void stopAll() {
        sensors.values().forEach(SensorNode::stop);
    }

    public void startNode(String id) {
        SensorNode node = sensors.get(id);
        if (node != null) {
            node.start();
        }
    }

    public void stopNode(String id) {
        SensorNode node = sensors.get(id);
        if (node != null) {
            node.stop();
        }
    }

    public int count() {
        return sensors.size();
    }
}