package com.example.studentsaveingsdatabase.mapper;

import com.example.studentsaveingsdatabase.dto.request.patch.DurationPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.DurationPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.DurationPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.DurationResponseDto;
import com.example.studentsaveingsdatabase.entitys.Brand;
import com.example.studentsaveingsdatabase.entitys.Duration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IDurationMapper {
    // Response Mapper
    public Duration ResponseDtoToEntity(DurationResponseDto duration);
    public DurationResponseDto EntityToResponse(Duration duration);

    // Request Mapper – patch
    public Duration PatchDtoToEntity(DurationPatchRequestDto duration);
    public DurationPatchRequestDto EntityToPatchDto(Duration duration);

    // Request Mapper – post
    public Duration PostDtoToEntity(DurationPostRequestDto duration);
    public DurationPostRequestDto EntityToPostDto(Duration duration);

    // Request Mapper – put
    public Duration PutDtoToEntity(DurationPutRequestDto duration);
    public DurationResponseDto EntityToPutDto(Duration duration);
}
