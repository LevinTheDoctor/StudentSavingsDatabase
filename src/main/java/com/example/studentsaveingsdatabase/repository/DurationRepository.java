package com.example.studentsaveingsdatabase.repository;

import com.example.studentsaveingsdatabase.entitys.Duration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DurationRepository extends JpaRepository<Duration, UUID> {
}
