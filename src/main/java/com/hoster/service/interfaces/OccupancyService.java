package com.hoster.service.interfaces;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.OccupancyResponse;

import java.util.List;
import java.util.UUID;

public interface OccupancyService {

    OccupancyResponse checkIn(
            OccupancyRequest request);

    OccupancyResponse checkOut(
            UUID occupancyId);

    List<OccupancyResponse> getActiveOccupancies();

    List<OccupancyResponse> getOccupancyHistory();

    OccupancyResponse getOccupancyById(
            UUID occupancyId);
}
