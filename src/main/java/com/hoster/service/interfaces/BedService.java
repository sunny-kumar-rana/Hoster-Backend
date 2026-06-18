package com.hoster.service.interfaces;

import com.hoster.dto.request.BedRequest;
import com.hoster.dto.response.BedResponse;

import java.util.List;
import java.util.UUID;

public interface BedService {
    BedResponse createBed(BedRequest request);
    List<BedResponse> getAllBeds();
    BedResponse getBedById(UUID bedId);
}
