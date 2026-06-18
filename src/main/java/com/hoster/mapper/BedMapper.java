package com.hoster.mapper;

import com.hoster.dto.request.BedRequest;
import com.hoster.dto.response.BedResponse;
import com.hoster.entity.Bed;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BedMapper{
    Bed toEntity(BedRequest request);

    BedResponse toResponse(Bed bed);

    List<BedResponse> toResponseList(List<Bed> beds);
}
