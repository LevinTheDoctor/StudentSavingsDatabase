package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Offer;

import java.net.URI;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record OfferResponseDto(
        UUID id,
        String offerName,
        String offerDescription,
        URI offerLink,
        String offerCode,
        URI offerImageLink,
        BrandResponseDto brand,
        DurationResponseDto duration,
        ProviderResponseDto provider,
        SavingResponseDto saving,
        Set<CategoryResponseDto> categories
){
    public static OfferResponseDto from(Offer offer){
        return new OfferResponseDto(
                offer.getId(),
                offer.getOfferName(),
                offer.getOfferDescription(),
                offer.getOfferLink(),
                offer.getOfferCode(),
                offer.getOfferImageLink(),
                BrandResponseDto.fromBrand(offer.getBrand()),
                DurationResponseDto.fromDuration(offer.getDuration()),
                ProviderResponseDto.fromProvider(offer.getProvider()),
                SavingResponseDto.fromSaving(offer.getSaving()),
                offer.getCategories().stream()
                .map(CategoryResponseDto::fromCategory)
                .collect(Collectors.toSet())
        );
    }
}
