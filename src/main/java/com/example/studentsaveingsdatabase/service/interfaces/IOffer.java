package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.entitys.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IOffer extends JpaRepository<Offer, UUID> {
}
