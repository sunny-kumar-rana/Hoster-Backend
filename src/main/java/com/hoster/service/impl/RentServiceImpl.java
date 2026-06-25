package com.hoster.service.impl;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.RentResponse;
import com.hoster.entity.Rent;
import com.hoster.entity.Resident;
import com.hoster.enums.PaymentStatus;
import com.hoster.exception.DuplicateResourceException;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.RentMapper;
import com.hoster.repository.RentRepository;
import com.hoster.repository.ResidentRepository;
import com.hoster.service.interfaces.RentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RentServiceImpl implements RentService {
    private final RentRepository rentRepository;
    private final RentMapper rentMapper;
    private final ResidentRepository residentRepository;


    @Override
    public RentResponse createRent(RentRequest request) {
        Rent rent = rentMapper.toEntity(request);
        Resident resident = residentRepository.findById(request.getResidentId()).orElseThrow(()-> new ResourceNotFoundException("Resident not found"));

        rent.setResident(resident);
        rent.setStatus(PaymentStatus.PENDING);
        return rentMapper.toResponse(rentRepository.save(rent));
    }

    @Override
    public RentResponse payRent(UUID rentId) {
        Rent rent = rentRepository.findById(rentId).orElseThrow(()-> new ResourceNotFoundException("Rent not found"));

        if (rent.getStatus() == PaymentStatus.PAID) {
            throw new DuplicateResourceException(
                    "Rent already paid");
        }

        rent.setStatus(PaymentStatus.PAID);
        rent.setPaidDate(LocalDate.now());

        return rentMapper.toResponse(rentRepository.save(rent));
    }

    @Override
    public List<RentResponse> getRentsByResident(UUID residentId) {
        return rentMapper.toResponseList(rentRepository.findByResident(residentId));
    }

    @Override
    public Page<RentResponse> getPendingRents(Pageable pageable) {
        Page<Rent> rents = rentRepository.findByStatus(PaymentStatus.PENDING, pageable);
        return rents.map(rentMapper::toResponse);
    }

    @Override
    public Page<RentResponse> getOverdueRents(Pageable pageable) {
        Page<Rent> rents = rentRepository.findByDueDateBeforeAndStatus(LocalDate.now(), PaymentStatus.PENDING, pageable);
        return rents.map(rentMapper::toResponse);
    }
}
