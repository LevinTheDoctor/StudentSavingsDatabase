package com.example.studentsaveingsdatabase.dto.request.post;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProviderPostRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    private String link;
}
