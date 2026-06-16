package com.hoster.mapper;

import com.hoster.dto.request.HostelRequest;
import com.hoster.dto.response.HostelResponse;
import com.hoster.entity.Hostel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HostelMapper {

    Hostel toEntity(HostelRequest request);

    HostelResponse toResponse(Hostel hostel);

    List<HostelResponse> toResponseList(List<Hostel> hostels);
}
