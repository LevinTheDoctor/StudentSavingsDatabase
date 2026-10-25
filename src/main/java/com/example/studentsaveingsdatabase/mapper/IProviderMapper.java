package com.example.studentsaveingsdatabase.mapper;

import com.example.studentsaveingsdatabase.dto.request.patch.ProviderPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.ProviderPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.ProviderPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.ProviderResponseDto;
import com.example.studentsaveingsdatabase.entitys.Provider;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IProviderMapper {
    // Response Mapper
    public Provider ResponseDtoToEntity(ProviderResponseDto providerResponseDto);
    public ProviderResponseDto EntityToProviderResponse(Provider provider);

    // Request Mapper – patch
    public Provider PatchDtoToEntity(ProviderPatchRequestDto providerPatchRequestDto);
    public ProviderPatchRequestDto EntityToProviderPatchDto(Provider provider);

    // Request Mapper – post
    public Provider PostDtoToProvider(ProviderPostRequestDto providerPostRequestDto);
    public ProviderPostRequestDto EntityToProviderPostRequestDto(Provider provider);

    // Request Mapper – put
    public Provider PutDtoToEntity(ProviderPutRequestDto providerPutRequestDto);
    public ProviderPutRequestDto EntityToProviderPutRequestDto(Provider provider);
}
