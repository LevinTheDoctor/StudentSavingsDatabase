package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.BrandPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.BrandPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.BrandPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.BrandResponseDto;

import java.util.UUID;

public interface BrandCrudService extends CrudService<BrandPatchRequestDto, BrandPostRequestDto, BrandPutRequestDto,BrandResponseDto,UUID> {

}
