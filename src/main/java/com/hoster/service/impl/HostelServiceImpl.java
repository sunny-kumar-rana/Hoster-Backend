package com.hoster.service.impl;

import com.hoster.dto.request.HostelRequest;
import com.hoster.dto.response.HostelResponse;
import com.hoster.entity.Hostel;
import com.hoster.entity.User;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.HostelMapper;
import com.hoster.repository.HostelRepository;
import com.hoster.repository.UserRepository;
import com.hoster.service.interfaces.HostelService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HostelServiceImpl implements HostelService {
    private final HostelRepository hostelRepository;
    private final HostelMapper hostelMapper;
    private final UserRepository userRepository;

    @Override
    public HostelResponse createHostel(HostelRequest request) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Owner not found"));

        Hostel hostel = hostelMapper.toEntity(request);
        hostel.setOwner(owner);
        hostel.setActive(true);

        Hostel savedHostel = hostelRepository.save(hostel);
        return hostelMapper.toResponse(savedHostel);
    }

    @Override
    public List<HostelResponse> getAllHostels() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("No such user found"));

        List<Hostel> hostels = hostelRepository.findByOwner(owner);

        return hostelMapper.toResponseList(hostels);
    }

    @Override
    public HostelResponse getHostelById(UUID hostelId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Hostel not found"));
        Hostel hostel = hostelRepository.findById(hostelId).orElseThrow(()-> new ResourceNotFoundException("Hostel not found"));

        if(!hostel.getOwner().getId().equals(owner.getId())){
            throw new ResourceNotFoundException("Hostel not found");
        }

        return hostelMapper.toResponse(hostel);
    }
}
