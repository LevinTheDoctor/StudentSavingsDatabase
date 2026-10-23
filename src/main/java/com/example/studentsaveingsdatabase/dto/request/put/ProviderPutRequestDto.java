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
public class ProviderPutRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    private String link;
}
