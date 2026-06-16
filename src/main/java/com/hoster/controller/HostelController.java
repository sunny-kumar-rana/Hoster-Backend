package com.hoster.controller;

import com.hoster.dto.request.HostelRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.HostelResponse;
import com.hoster.service.interfaces.HostelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/hostels")
@RequiredArgsConstructor
public class HostelController {
    private final HostelService hostelService;

    @PostMapping
    public ApiResponse<HostelResponse> createHostel(@Valid @RequestBody HostelRequest request){
        HostelResponse response = hostelService.createHostel(request);

        return new ApiResponse<>(true, "Hostel created successfully", response, LocalDateTime.now());
    }

    @GetMapping
    public ApiResponse<List<HostelResponse>> getAllHostels(){
        List<HostelResponse> responses = hostelService.getAllHostels();

        return new ApiResponse<>(true, "All Hostels fetched", responses, LocalDateTime.now());
    }

    @GetMapping("/{hostelId}")
    public ApiResponse<HostelResponse> getHostel(@PathVariable UUID hostelId){
        HostelResponse response = hostelService.getHostelById(hostelId);

        return new ApiResponse<>(true, "Hostel fetched", response, LocalDateTime.now());
    }
}
