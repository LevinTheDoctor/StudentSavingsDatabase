package com.example.studentsaveingsdatabase.dto.request.post;

import com.example.studentsaveingsdatabase.enums.SavingTypes;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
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
public class SavingPostRequestDto {
    @NotNull
    private SavingTypes type;

    private BigDecimal amount;

    private Currency currency;

    @DecimalMin("0")
    @DecimalMax("100")
    private BigDecimal percentage;
}
