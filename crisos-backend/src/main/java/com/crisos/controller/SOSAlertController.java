package com.example.crisos.controller;

import com.example.crisos.model.SOSAlert;
import com.example.crisos.service.SOSAlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sos")
@CrossOrigin(origins = "*") // allow frontend access
public class SOSAlertController {

    private final SOSAlertService service;

    public SOSAlertController(SOSAlertService service) {
        this.service = service;
    }

    @PostMapping("/send")
    public SOSAlert sendAlert(@RequestBody SOSAlert alert) {
        return service.sendAlert(alert);
    }

    @GetMapping("/alerts")
    public List<SOSAlert> getAllAlerts() {
        return service.getAllAlerts();
    }
}
