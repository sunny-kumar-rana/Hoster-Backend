package com.hoster.mapper;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.OccupancyResponse;
import com.hoster.entity.Occupancy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OccupancyMapper {

    Occupancy toEntity(OccupancyRequest request);

    @Mapping(target = "residentId",
            source = "resident.id")
    @Mapping(target = "residentName",
            source = "resident.fullName")
    @Mapping(target = "bedId",
            source = "bed.id")
    @Mapping(target = "bedNumber",
            source = "bed.bedNumber")
    OccupancyResponse toResponse(Occupancy occupancy);

    List<OccupancyResponse> toResponseList(
            List<Occupancy> occupancies);
}
