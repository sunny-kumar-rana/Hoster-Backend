package com.hoster.service.interfaces;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.OccupancyResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface OccupancyService {

    OccupancyResponse checkIn(
            OccupancyRequest request);

    OccupancyResponse checkOut(
            UUID occupancyId);

    Page<OccupancyResponse> getActiveOccupancies(Pageable pageable);

    Page<OccupancyResponse> getOccupancyHistory(Pageable pageable);

    OccupancyResponse getOccupancyById(
            UUID occupancyId);
}
