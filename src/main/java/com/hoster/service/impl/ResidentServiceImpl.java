package com.hoster.service.impl;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.entity.Resident;
import com.hoster.exception.DuplicateResourceException;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.ResidentMapper;
import com.hoster.repository.ResidentRepository;
import com.hoster.service.interfaces.ResidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResidentServiceImpl implements ResidentService {
    private final ResidentRepository residentRepository;
    private final ResidentMapper residentMapper;


    @Override
    public ResidentResponse createResident(ResidentRequest request) {
        if(residentRepository.existsByAadharNumber(request.getAadharNumber())){
            throw new DuplicateResourceException("Aadhar Number already exists");
        }
        Resident resident = residentMapper.toEntity(request);
        resident.setJoiningDate(LocalDate.now());
        resident.setActive(true);

        return residentMapper.toResponse(residentRepository.save(resident));
    }

    @Override
    public List<ResidentResponse> getAllResidents() {
        return residentMapper.toResponseList(residentRepository.findAll());
    }

    @Override
    public ResidentResponse getResidentById(UUID residentId) {
        return residentMapper.toResponse(residentRepository.findById(residentId).orElseThrow(()-> new ResourceNotFoundException("Resident not found")));
    }
}
