package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.entitys.Saving;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SavingCrudService extends JpaRepository<Saving, UUID> {
}
