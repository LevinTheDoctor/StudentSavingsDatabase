package com.example.studentsaveingsdatabase.dto.response;

import com.example.studentsaveingsdatabase.entitys.Saving;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

public record SavingResponseDto(
        UUID id,
        String saveingType,
        BigDecimal amount,
        Currency currency,
        BigDecimal precentage
) {
    public static SavingResponseDto fromSaving(Saving saving) {
        return new SavingResponseDto(
                saving.getId(),
                saving.getType().toString(),
                saving.getMoney().amount(),
                saving.getMoney().currency(),
                saving.getPercentage().value()
        );
    }
}
