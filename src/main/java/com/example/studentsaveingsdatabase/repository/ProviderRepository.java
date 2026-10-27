package com.example.studentsaveingsdatabase.repository;

import com.example.studentsaveingsdatabase.entitys.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProviderRepository extends JpaRepository<Category, UUID> {
}
