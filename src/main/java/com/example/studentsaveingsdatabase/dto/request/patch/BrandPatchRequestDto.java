package com.example.studentsaveingsdatabase.dto.request.patch;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandPatchRequestDto {
    private String name;

    private Set<UUID> categoryIds;
}
