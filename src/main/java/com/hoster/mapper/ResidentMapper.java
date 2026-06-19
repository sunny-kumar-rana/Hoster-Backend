package com.hoster.mapper;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.entity.Resident;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResidentMapper {
    Resident toEntity(ResidentRequest request);
    ResidentResponse toResponse(Resident resident);
    List<ResidentResponse> toResponseList(List<Resident> residents);
}
