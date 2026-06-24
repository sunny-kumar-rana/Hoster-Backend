package com.hoster.service.interfaces;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ResidentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ResidentService {
    ResidentResponse createResident(ResidentRequest request);

    Page<ResidentResponse> getAllResidents(Pageable pageable);

    List<ResidentResponse> searchResidents(String name);

    ResidentResponse searchByAadharNumber(String aadharNumber);

    ResidentResponse getResidentById(UUID residentId);
}
