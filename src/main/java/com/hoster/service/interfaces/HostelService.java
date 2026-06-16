package com.hoster.service.interfaces;

import com.hoster.dto.request.HostelRequest;
import com.hoster.dto.response.HostelResponse;

import java.util.List;
import java.util.UUID;

public interface HostelService {

    HostelResponse createHostel(HostelRequest request);

    List<HostelResponse> getAllHostels();

    HostelResponse getHostelById(UUID hostelId);
}
