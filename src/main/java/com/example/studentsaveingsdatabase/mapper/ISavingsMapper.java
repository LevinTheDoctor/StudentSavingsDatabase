package com.example.studentsaveingsdatabase.mapper;

import com.example.studentsaveingsdatabase.dto.request.patch.SavingPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.SavingPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.SavingPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.SavingResponseDto;
import com.example.studentsaveingsdatabase.entitys.Saving;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ISavingsMapper {

    // Response Mapper
    public Saving ResponseDtoToEntity(SavingResponseDto savingResponseDto);
    public SavingResponseDto EntityToSavingResponseDto(Saving saving);

    // Request Mapper – patch
    public Saving PatchDtoToEntity(SavingPatchRequestDto savingPatchRequestDto);
    public SavingPatchRequestDto EntityToSavingPatchDto(Saving saving);

    // Request Mapper – post
    public Saving PostDtoToEntity(SavingPostRequestDto savingPostRequestDto);
    public SavingPostRequestDto EntityToSavingPostDto(Saving saving);

    // Request Mapper – put
    public Saving PutDtoToEntity(SavingPutRequestDto savingPutRequestDto);
    public SavingPutRequestDto EntityToSavingPutRequestDto(Saving saving);
}
