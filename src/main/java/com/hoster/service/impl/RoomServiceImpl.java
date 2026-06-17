package com.hoster.service.impl;

import com.hoster.dto.request.RoomRequest;
import com.hoster.dto.response.RoomResponse;
import com.hoster.entity.Hostel;
import com.hoster.entity.Room;
import com.hoster.entity.User;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.RoomMapper;
import com.hoster.repository.HostelRepository;
import com.hoster.repository.RoomRepository;
import com.hoster.repository.UserRepository;
import com.hoster.service.interfaces.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;
    private final UserRepository userRepository;
    private final HostelRepository hostelRepository;


    @Override
    public RoomResponse createRoom(RoomRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("No such hostels"));

        Hostel ownerHostel = hostelRepository.findByIdAndOwner(request.getHostelId(), owner).orElseThrow(()-> new ResourceNotFoundException("Hostel not found"));

        Room room = roomMapper.toEntity(request);
        room.setHostel(ownerHostel);
        room.setOccupiedBeds(0);
        room.setActive(true);
        Room savedRoom = roomRepository.save(room);
        return roomMapper.toResponse(savedRoom);
    }

    @Override
    public List<RoomResponse> getAllRooms() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Room Not found"));
        List<Hostel> hostels = hostelRepository.findByOwner(owner);
        List<Room> rooms = roomRepository.findByHostelIn(hostels);

        return roomMapper.toResponseList(rooms);
    }

    @Override
    public RoomResponse getRoomById(UUID roomId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Room not found"));
        Room room = roomRepository.findByIdAndHostelOwner(roomId, owner).orElseThrow(()-> new ResourceNotFoundException("Room not found"));
        return roomMapper.toResponse(room);
    }
}
