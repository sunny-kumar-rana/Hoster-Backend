package com.hoster.service.impl;

import com.hoster.dto.request.BedRequest;
import com.hoster.dto.response.BedResponse;
import com.hoster.entity.Bed;
import com.hoster.entity.Room;
import com.hoster.entity.User;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.BedMapper;
import com.hoster.repository.BedRepository;
import com.hoster.repository.RoomRepository;
import com.hoster.repository.UserRepository;
import com.hoster.service.interfaces.BedService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class BedServiceImpl implements BedService {
    private final BedRepository bedRepository;
    private final BedMapper bedMapper;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    @Override
    public BedResponse createBed(BedRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Owner not found"));
        Room room = roomRepository.findByIdAndHostelOwner(request.getRoomId(), owner).orElseThrow(()-> new ResourceNotFoundException("No such rooms"));
        Bed bed = bedMapper.toEntity(request);
        bed.setRoom(room);
        bed.setActive(true);
        bed.setOccupied(false);

        Bed savedBed = bedRepository.save(bed);

        return bedMapper.toResponse(savedBed);
    }

    @Override
    public List<BedResponse> getAllBeds() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Owner not found"));
        return bedMapper.toResponseList(bedRepository.findByRoomHostelOwner(owner));
    }

    @Override
    public BedResponse getBedById(UUID bedId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Owner not found"));
        return bedMapper.toResponse(bedRepository.findByIdAndRoomHostelOwner(bedId, owner).orElseThrow(()-> new ResourceNotFoundException("Bed not found")));
    }
}
