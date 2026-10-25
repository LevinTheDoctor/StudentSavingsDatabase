package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.entitys.Duration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DurationCrudService extends JpaRepository<Duration, UUID> {
}
