package com.richard.alert.infrastructure.persistence.repositories;

import com.richard.alert.infrastructure.persistence.entities.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}
