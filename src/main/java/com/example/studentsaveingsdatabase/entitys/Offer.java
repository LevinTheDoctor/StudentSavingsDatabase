package com.example.studentsaveingsdatabase.entitys;

import jakarta.persistence.*;
import lombok.*;

import java.net.URI;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "offer")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Offer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "offer_name", nullable = false)
    private String offerName;

    @Column(name = "offer_description", nullable = false,columnDefinition = "TEXT")
    private String offerDescription;

    @Column(name = "offer_link", nullable = false,columnDefinition = "TEXT")
    private URI offerLink;

    @Column(name="offer_code", nullable = false, columnDefinition = "TEXT")
    private String offerCode;

    @Column(name = "offer_image_link", nullable = true,columnDefinition = "TEXT")
    private URI offerImageLink;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "offer_category",
            joinColumns = @JoinColumn(name = "offer_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "duration_id", nullable = false)
    private Duration duration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private Provider provider;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "saving_id", nullable = false)
    private Saving saving;




}
