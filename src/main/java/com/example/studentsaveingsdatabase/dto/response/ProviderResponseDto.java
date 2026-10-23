package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Provider;

import java.util.UUID;

public record ProviderResponseDto(
        UUID id,
        String name,
        String link
) {
    public static ProviderResponseDto fromProvider(Provider provider) {
        return new ProviderResponseDto(
                provider.getId(),
                provider.getName(),
                provider.getLink()
        );
    }
}
