package telemetry_service.controller;

import org.springframework.web.bind.annotation.*;
import telemetry_service.TelemetryData;

@RestController
public class TelemetryController {

    @GetMapping("/telemetry")
    public String getTelemetry() {
        return "Telemetry Service is working";
    }

    @PostMapping("/telemetry")
    public TelemetryData receiveTelemetry(@RequestBody TelemetryData data) {
        return data;
    }
}