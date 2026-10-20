package com.example.studentsaveingsdatabase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Tabel(name = "provider")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class provider {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    private String name;

    private String link;
}
