package com.hoster.mapper;


import com.hoster.dto.request.RoomRequest;
import com.hoster.dto.response.RoomResponse;
import com.hoster.entity.Room;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    Room toEntity(RoomRequest request);

    RoomResponse toResponse(Room room);

    List<RoomResponse> toResponseList(List<Room> rooms);
}
