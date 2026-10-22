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
public class duration {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "duartion_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DurationTypes durationType;

    @Column(name = "gueltig_ab",nullable = true)
    private LocalDate gueltigAb;

    @Column(name = "gueltig_bis",nullable = true)
    private LocalDate gueltigBis;

    @Column(name = "is_active",nullable = false)
    @Builder.Default
    private boolean isActive = false;
}
