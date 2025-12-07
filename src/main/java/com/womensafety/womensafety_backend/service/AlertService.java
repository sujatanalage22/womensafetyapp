package com.womensafety.womensafety_backend.service;

import com.womensafety.womensafety_backend.model.Alert;
import com.womensafety.womensafety_backend.repo.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository repo;

    public AlertService(AlertRepository repo) {
        this.repo = repo;
    }

    // Create SOS Alert
    public Alert createAlert(Alert alert) {
        return repo.save(alert);
    }

    // Get all active alerts
    public List<Alert> getActiveAlerts() {
        return repo.findByActiveTrue();
    }

    // Resolve SOS alert
    public Alert resolveAlert(Long id) {
        Alert alert = repo.findById(id).orElse(null);
        if (alert != null) {
            alert.setActive(false);
            return repo.save(alert);
        }
        return null;
    }
}
