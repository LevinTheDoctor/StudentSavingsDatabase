package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Duration;

import java.time.LocalDate;
import java.util.UUID;

public record DurationResponseDto(
        UUID id,
        String durationType,
        LocalDate effectiveAsOf,
        LocalDate effectiveUntil,
        boolean isActive
) {
    public static DurationResponseDto fromDuration(Duration duration) {
        return new DurationResponseDto(
                duration.getId(),
                duration.getDurationType().toString(),
                duration.getEffectiveAsOf(),
                duration.getEffectiveUntil(),
                duration.isActive()
        );
    }
}
