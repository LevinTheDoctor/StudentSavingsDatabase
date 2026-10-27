package com.example.studentsaveingsdatabase.repository;

import com.example.studentsaveingsdatabase.entitys.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BrandRepository extends JpaRepository<Brand, UUID> {
}
