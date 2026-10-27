package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.DurationPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.DurationPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.DurationPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.DurationResponseDto;

import java.util.UUID;

public interface DurationCrudService extends CrudService<DurationPatchRequestDto, DurationPostRequestDto, DurationPutRequestDto, DurationResponseDto,UUID> {
}
