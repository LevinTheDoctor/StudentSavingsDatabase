package com.example.studentsaveingsdatabase.mapper;

import com.example.studentsaveingsdatabase.dto.request.patch.BrandPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.BrandPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.BrandPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.BrandResponseDto;
import com.example.studentsaveingsdatabase.entitys.Brand;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IBrandMapper {

   // Response Mapper
    public Brand ResponseDtoToEntity(BrandResponseDto brandResponseDto);
    public BrandResponseDto EntityToResponseDto(Brand brand);

    // Request Mapper – patch
    public Brand PatchDtoToEntity(BrandPatchRequestDto brandPatchRequestDto);
    public BrandPatchRequestDto EntityToPatchDto(Brand brand);

    // Request Mapper – post
    public Brand PostDtoToEntity(BrandPostRequestDto brandPostRequestDto);
    public BrandPostRequestDto EntityToPostDto(Brand brand);

    // Request Mapper – put
    public Brand PutDtoToEntity(BrandPutRequestDto brandPutRequestDto);
    public BrandPutRequestDto EntityToPutDto(Brand brand);

}
