package com.example.studentsaveingsdatabase.repository;

import com.example.studentsaveingsdatabase.entitys.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
