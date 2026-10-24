package com.example.studentsaveingsdatabase.dto.request.post;

import com.example.studentsaveingsdatabase.enums.DurationTypes;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DurationPostRequestDto {
    @NotNull
    private DurationTypes durationType;

    private LocalDate effectiveAsOf;

    private LocalDate effectiveUntil;

    private Boolean isActive;
}
