package com.womensafety.womensafety_backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.womensafety.womensafety_backend.model.Alert;
import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByActiveTrue();
}
