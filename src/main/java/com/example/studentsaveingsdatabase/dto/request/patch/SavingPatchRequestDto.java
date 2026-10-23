package com.example.studentsaveingsdatabase.dto.request.patch;

import com.example.studentsaveingsdatabase.enums.SavingTypes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Currency;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SavingPatchRequestDto {
    private SavingTypes type;

    private BigDecimal amount;

    private Currency currency;

    private BigDecimal percentage;
}
