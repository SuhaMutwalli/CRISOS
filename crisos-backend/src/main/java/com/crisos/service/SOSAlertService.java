package com.example.crisos.service;

import com.example.crisos.model.SOSAlert;
import com.example.crisos.repository.SOSAlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SOSAlertService {

    private final SOSAlertRepository repository;

    public SOSAlertService(SOSAlertRepository repository) {
        this.repository = repository;
    }

    public SOSAlert sendAlert(SOSAlert alert) {
        return repository.save(alert);
    }

    public List<SOSAlert> getAllAlerts() {
        return repository.findAll();
    }
}
