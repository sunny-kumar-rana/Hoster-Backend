package com.hoster.mapper;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.RentResponse;
import com.hoster.entity.Rent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RentMapper {
    Rent toEntity(RentRequest request);

    @Mapping(target = "residentId",
             source = "resident.id")
    @Mapping(target = "residentName",
             source = "resident.fullName")
    RentResponse toResponse(Rent rent);

    List<RentResponse> toResponseList(List<Rent> rents);
}
