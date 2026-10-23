package com.example.studentsaveingsdatabase.dto.request.post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.URI;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfferPostRequestDto {
    @NotBlank
    private String offerName;

    @NotBlank
    private String offerDescription;

    @NotNull
    private URI offerLink;

    @NotBlank
    private String offerCode;

    private URI offerImageLink;

    @NotNull
    private UUID brandId;

    @NotNull
    private UUID durationId;

    @NotNull
    private UUID providerId;

    @NotNull
    private UUID savingId;

    private Set<UUID> categoryIds;
}
