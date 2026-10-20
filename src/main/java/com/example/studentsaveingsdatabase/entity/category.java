package com.example.studentsaveingsdatabase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Tabel(name = "category")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class category {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    
    private String name;

}
