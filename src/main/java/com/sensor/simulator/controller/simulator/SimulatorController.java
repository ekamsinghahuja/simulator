package com.sensor.simulator.controller.simulator;

import com.sensor.simulator.service.simulator.SimulatorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/simulator")
public class SimulatorController {

    private final SimulatorService simulator;

    public SimulatorController(SimulatorService simulator) {
        this.simulator = simulator;
    }

    @PostMapping("/nodes")
    public List<String> create(@RequestParam int count) {
        return simulator.createNodes(count);
    }

    @PostMapping("/start")
    public String start() {
        simulator.startAll();
        return "started";
    }

    @PostMapping("/stop")
    public String stop() {
        simulator.stopAll();
        return "stopped";
    }

    @PostMapping("/start/{id}")
    public String startNode(@PathVariable String id) {
        simulator.startNode(id);
        return "started " + id;
    }

    @PostMapping("/stop/{id}")
    public String stopNode(@PathVariable String id) {

        simulator.stopNode(id);
        return "stopped " + id;
    }

    @GetMapping("/count")
    public int count() {
        return simulator.count();
    }
}