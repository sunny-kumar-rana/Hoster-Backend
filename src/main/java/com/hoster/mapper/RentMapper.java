package com.hoster.mapper;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.RentResponse;
import com.hoster.entity.Rent;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RentMapper {
    Rent toEntity(RentRequest request);
    RentResponse toResponse(Rent rent);
    List<RentResponse> toResponseList(List<Rent> rents);
}
