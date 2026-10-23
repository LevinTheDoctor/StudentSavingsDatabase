package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Category;

import java.util.UUID;

public record CategoryResponseDto(
        UUID id,
        String name
) {
    public static CategoryResponseDto fromCategory(Category category) {
        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }
}
