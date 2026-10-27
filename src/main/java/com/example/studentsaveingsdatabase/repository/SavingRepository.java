package com.example.studentsaveingsdatabase.repository;

import com.example.studentsaveingsdatabase.entitys.Saving;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SavingRepository extends JpaRepository<Saving, UUID> {
}
