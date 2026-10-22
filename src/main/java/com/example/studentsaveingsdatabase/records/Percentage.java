package com.example.studentsaveingsdatabase.records;

import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.util.Objects;

@Embeddable
public record Percentage(BigDecimal value) {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    public Percentage{
        Objects.requireNonNull(value, "percentage must not be null");
        if (value.compareTo(BigDecimal.ZERO) < 0 || value.compareTo(HUNDRED) > 0) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100: " + value);
        }
    }



}
