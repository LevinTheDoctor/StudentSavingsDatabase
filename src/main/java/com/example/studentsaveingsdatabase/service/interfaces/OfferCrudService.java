package com.example.studentsaveingsdatabase.service.interfaces;

import com.example.studentsaveingsdatabase.dto.request.patch.OfferPatchRequestDto;
import com.example.studentsaveingsdatabase.dto.request.post.OfferPostRequestDto;
import com.example.studentsaveingsdatabase.dto.request.put.OfferPutRequestDto;
import com.example.studentsaveingsdatabase.dto.response.OfferResponseDto;

import java.util.UUID;

public interface OfferCrudService extends CrudService<OfferPatchRequestDto, OfferPostRequestDto, OfferPutRequestDto, OfferResponseDto,UUID> {
}
