package com.example.studentsaveingsdatabase.dto.request.put;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryPutRequestDto {
    @NotBlank
    private String name;
}
