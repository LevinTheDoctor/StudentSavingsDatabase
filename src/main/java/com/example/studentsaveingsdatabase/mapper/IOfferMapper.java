package com.example.studentsaveingsdatabase.mapper;

import com.example.studentsaveingsdatabase.dto.request.patch.OfferPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.OfferPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.OfferPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.OfferResponseDto;
import com.example.studentsaveingsdatabase.entitys.Offer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IOfferMapper {
    // Response Mapper
    public Offer ResponseDtoToEntity(OfferResponseDto offer);
    public OfferResponseDto EntityToOfferResponse(Offer offer);

    // Request Mapper – patch
    public Offer PatchDtoToEntity(OfferPatchRequestDto offerPatchRequestDto);
    public OfferPatchRequestDto EntityToPatchDto(Offer offer);

    // Request Mapper – post
    public Offer PostDtoToEntity(OfferPostRequestDto offerPostRequestDto);
    public OfferPostRequestDto EntityToPostDto(Offer offer);

    // Request Mapper – put
    public Offer PutDtoToEntity(OfferPutRequestDto offerPutRequestDto);
    public OfferPutRequestDto EntityToPutDto(Offer offer);
}
