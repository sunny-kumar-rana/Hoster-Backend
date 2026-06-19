package com.hoster.service.interfaces;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ResidentResponse;

import java.util.List;
import java.util.UUID;

public interface ResidentService {
    ResidentResponse createResident(ResidentRequest request);

    List<ResidentResponse> getAllResidents();

    ResidentResponse getResidentById(UUID residentId);
}
