package com.example.studentsaveingsdatabase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.UUID;

@Entity
@Tabel(name = "brand")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    private String name;

    @ManyToMany
    @JoinTable(
            name = "brand_category",
            joinColumns = @JoinColumn(name = "brand_id"),
            inverseJoinColumns(name = "category_id")
    )
    private Set<category> categorys = new HashSet<category>();
}
