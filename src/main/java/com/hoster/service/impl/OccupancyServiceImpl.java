package com.hoster.service.impl;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.OccupancyResponse;
import com.hoster.entity.Bed;
import com.hoster.entity.Occupancy;
import com.hoster.entity.Resident;
import com.hoster.entity.Room;
import com.hoster.exception.DuplicateResourceException;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.OccupancyMapper;
import com.hoster.repository.BedRepository;
import com.hoster.repository.OccupancyRepository;
import com.hoster.repository.ResidentRepository;
import com.hoster.repository.RoomRepository;
import com.hoster.service.interfaces.OccupancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OccupancyServiceImpl implements OccupancyService {
    private final OccupancyRepository occupancyRepository;
    private final BedRepository bedRepository;
    private final ResidentRepository residentRepository;
    private final RoomRepository roomRepository;
    private final OccupancyMapper occupancyMapper;


    @Override
    @Transactional
    public OccupancyResponse checkIn(OccupancyRequest request) {
        Resident resident = residentRepository.findById(request.getResidentId()).orElseThrow(()-> new ResourceNotFoundException("Resident not found"));
        Bed bed = bedRepository.findById(request.getBedId()).orElseThrow(()-> new ResourceNotFoundException("Bed not found"));

        if (occupancyRepository.existsByBedAndActiveTrue(bed)){
            throw new DuplicateResourceException("Bed already occupied");
        }
        if(occupancyRepository.existsByResidentAndActiveTrue(resident)){
            throw new DuplicateResourceException("Resident already assigned");
        }

        Room room = bed.getRoom();
        room.setOccupiedBeds(room.getOccupiedBeds()+1);

        bed.setOccupied(true);

        bedRepository.save(bed);
        roomRepository.save(room);

        Occupancy occupancy = new Occupancy();
        occupancy.setActive(true);
        occupancy.setBed(bed);
        occupancy.setResident(resident);
        occupancy.setCheckInDate(LocalDate.now());

        Occupancy savedOccupancy = occupancyRepository.save(occupancy);
        return occupancyMapper.toResponse(savedOccupancy);
    }

    @Override
    @Transactional
    public OccupancyResponse checkOut(UUID occupancyId) {
        Occupancy occupancy = occupancyRepository.findById(occupancyId).orElseThrow(()-> new ResourceNotFoundException("Occupancy not found"));

        if (!occupancy.isActive()){
            throw new DuplicateResourceException("Occupancy already checked out");
        }

        Bed bed = occupancy.getBed();
        Room room = bed.getRoom();

        bed.setOccupied(false);
        room.setOccupiedBeds(room.getOccupiedBeds()-1);

        bedRepository.save(bed);
        roomRepository.save(room);

        occupancy.setActive(false);
        occupancy.setCheckOutDate(LocalDate.now());

        return occupancyMapper.toResponse(occupancyRepository.save(occupancy));
    }

    @Override
    public Page<OccupancyResponse> getActiveOccupancies(Pageable pageable) {
        Page<Occupancy> occupancies = occupancyRepository.findByActiveTrue(pageable);
        return occupancies.map(occupancyMapper::toResponse);
    }

    @Override
    public Page<OccupancyResponse> getOccupancyHistory(Pageable pageable) {
        Page<Occupancy> occupancies = occupancyRepository.findAll(pageable);
        return occupancies.map(occupancyMapper::toResponse);
    }

    @Override
    public OccupancyResponse getOccupancyById(UUID occupancyId) {
        return occupancyMapper.toResponse(occupancyRepository.findById(occupancyId).orElseThrow(()-> new ResourceNotFoundException("Occupancy not found")));
    }
}
