package com.example.studentsaveingsdatabase.dto.request.patch;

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
public class OfferPatchRequestDto {
    private String offerName;

    private String offerDescription;

    private URI offerLink;

    private String offerCode;

    private URI offerImageLink;

    private UUID brandId;

    private UUID durationId;

    private UUID providerId;

    private UUID savingId;

    private Set<UUID> categoryIds;
}
