package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.CategoryPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.CategoryPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.CategoryPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.CategoryResponseDto;

import java.util.UUID;

public interface CategoryCrudService extends CrudService<CategoryPatchRequestDto, CategoryPostRequestDto, CategoryPutRequestDto, CategoryResponseDto,UUID> {
}
