package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.SavingPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.SavingPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.SavingPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.SavingResponseDto;

import java.util.UUID;

public interface SavingCrudService extends CrudService<SavingPatchRequestDto, SavingPostRequestDto, SavingPutRequestDto, SavingResponseDto,UUID> {
}
