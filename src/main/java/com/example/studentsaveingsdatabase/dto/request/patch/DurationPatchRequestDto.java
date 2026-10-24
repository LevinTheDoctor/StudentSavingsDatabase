package com.example.studentsaveingsdatabase.dto.request.patch;

import com.example.studentsaveingsdatabase.enums.DurationTypes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DurationPatchRequestDto {
    private DurationTypes durationType;

    private LocalDate effectiveAsOf;

    private LocalDate effectiveUntil;

    private Boolean isActive;
}
