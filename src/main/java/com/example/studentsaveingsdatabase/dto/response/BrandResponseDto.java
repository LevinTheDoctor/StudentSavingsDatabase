package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Brand;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record BrandResponseDto(
        UUID id,
        String name,
        Set<CategoryResponseDto> categories
){
    public static BrandResponseDto fromBrand(Brand brand) {
        return new BrandResponseDto(
                brand.getId(),
                brand.getName(),
                brand.getCategories().stream()
                        .map(CategoryResponseDto::fromCategory)
                        .collect(Collectors.toSet())
        );
    }
}

