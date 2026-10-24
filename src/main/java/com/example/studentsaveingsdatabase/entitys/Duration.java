package com.example.studentsaveingsdatabase.entitys;

import jakarta.persistence.*;
import lombok.*;

import com.example.studentsaveingsdatabase.enums.DurationTypes;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "duration")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Duration {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "duartion_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DurationTypes durationType;

    @Column(name = "effective_as_od",nullable = true)
    private LocalDate effectiveAsOf;

    @Column(name = "effective_until",nullable = true)
    private LocalDate effectiveUntil;

    @Column(name = "is_active",nullable = false)
    @Builder.Default
    private boolean isActive = false;
}
