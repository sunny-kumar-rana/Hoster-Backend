package com.hoster.service.interfaces;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.RentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface RentService {
    RentResponse createRent(RentRequest request);
    RentResponse payRent(UUID rentId);
    List<RentResponse> getRentsByResident(UUID residentId);
    Page<RentResponse> getPendingRents(Pageable pageable);
    Page<RentResponse> getOverdueRents(Pageable pageable);
}
