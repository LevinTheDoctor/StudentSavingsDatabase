package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.ProviderPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.ProviderPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.ProviderPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.ProviderResponseDto;

import java.util.UUID;

public interface ProviderCrudService extends CrudService<ProviderPatchRequestDto, ProviderPostRequestDto, ProviderPutRequestDto, ProviderResponseDto,UUID> {
}
