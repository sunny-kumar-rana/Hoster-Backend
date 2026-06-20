package com.hoster.mapper;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.OccupancyResponse;
import com.hoster.entity.Occupancy;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OccupancyMapper {
    Occupancy toEntity(OccupancyRequest request);

    OccupancyResponse toResponse(Occupancy occupancy);

    List<OccupancyResponse> toResponseList(List<Occupancy> occupancies);
}
