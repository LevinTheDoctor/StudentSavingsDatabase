package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.entitys.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryCrudService extends JpaRepository<Category, UUID> {
}
