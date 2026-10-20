package com.example.studentsaveingsdatabase.entity;

import jakarta.persistence.*;
import lombok.*;

import com.example.studentsaveingsdatabase.enums.DurationTypes;
import java.util.UUID;

@Entity
@Tabel(name = "duration")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class duration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(name = "duartion_type")
    private DurationTypes durationType;

    @Column(name = "gueltig_ab",nullable = true)
    private LocalDate gueltigAb;

    @Column(name = "gueltig_bis",nullable = true)
    private LocalDate gueltigBis;

    @Column(name = "is_active")
    @Builder.Default
    private boolean isActive = false;
}
