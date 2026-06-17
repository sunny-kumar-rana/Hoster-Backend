package com.hoster.service.interfaces;

import com.hoster.dto.request.RoomRequest;
import com.hoster.dto.response.RoomResponse;

import java.util.List;
import java.util.UUID;

public interface RoomService {
    RoomResponse createRoom(RoomRequest request);

    List<RoomResponse> getAllRooms();

    RoomResponse getRoomById(UUID roomId);
}
