package com.hoster.controller;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.service.interfaces.ResidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/residents")
@RequiredArgsConstructor
public class ResidentController {
    private final ResidentService residentService;

    @PostMapping
    public ApiResponse<ResidentResponse> createResident(@Valid @RequestBody ResidentRequest request){
        return new ApiResponse<>(true, "Resident created", residentService.createResident(request), LocalDateTime.now());
    }

    @GetMapping
    public ApiResponse<List<ResidentResponse>> getAllResidents(){
        return new ApiResponse<>(true, "Fetched all Residents", residentService.getAllResidents(), LocalDateTime.now());
    }

    @GetMapping("/{residentId}")
    public ApiResponse<ResidentResponse> getResidentById(@PathVariable UUID residentId){
        return new ApiResponse<>(true, "Resident fetched", residentService.getResidentById(residentId), LocalDateTime.now());
    }
}
