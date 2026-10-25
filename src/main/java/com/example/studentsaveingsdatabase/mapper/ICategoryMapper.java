package com.example.studentsaveingsdatabase.mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.example.studentsaveingsdatabase.dto.request.post.CategoryPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.CategoryPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.CategoryResponseDto;
import com.example.studentsaveingsdatabase.entitys.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ICategoryMapper {
    // Respose Mapper
    Category ResponseDtoToEntity(CategoryResponseDto categoryResponseDto);
    CategoryResponseDto EntityToResponse(Category category);

    // Request Mapper – patch
    Category PatchDtoToEntity(CategoryResponseDto categoryResponseDto);
    CategoryResponseDto EntityToPatchDto(Category category);

    // Request Mapper – post
    Category PostDtoToEntity(CategoryPostRequestDto categoryPostRequestDto);
    CategoryPostRequestDto EntityToPostDto(Category category);

    // Request Mapper - put
    Category PutDtoToEntity(CategoryPutRequestDto categoryPutRequestDto);
    CategoryPutRequestDto EntityToPutDto(Category category);

}
