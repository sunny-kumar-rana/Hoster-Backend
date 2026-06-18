package com.hoster.controller;


import com.hoster.dto.request.RoomRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.RoomResponse;
import com.hoster.service.interfaces.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    public ApiResponse<RoomResponse> createRoom(@Valid @RequestBody RoomRequest request){
        RoomResponse response = roomService.createRoom(request);

        return new ApiResponse<>(true,"Room created successfully", response, LocalDateTime.now());
    }

    @GetMapping
    public ApiResponse<List<RoomResponse>> getAllRooms(){
        List<RoomResponse> responses = roomService.getAllRooms();

        return new ApiResponse<>(true, "All rooms fetched", responses, LocalDateTime.now());
    }

    @GetMapping("/{roomId}")
    public ApiResponse<RoomResponse> getRoomById(@PathVariable UUID roomId){
        RoomResponse response = roomService.getRoomById(roomId);

        return new ApiResponse<>(true, "Room fetched", response, LocalDateTime.now());
    }
}
