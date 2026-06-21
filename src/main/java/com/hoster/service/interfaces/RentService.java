package com.hoster.service.interfaces;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.RentResponse;

import java.util.List;
import java.util.UUID;

public interface RentService {
    RentResponse createRent(RentRequest request);
    RentResponse payRent(UUID rentId);
    List<RentResponse> getPendingRents();
    List<RentResponse> getOverdueRents();
}
