package com.hoster.controller;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.service.interfaces.ResidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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
    public ApiResponse<Page<ResidentResponse>> getAllResidents(@PageableDefault(size = 10) Pageable pageable){
        return new ApiResponse<>(true, "Fetched all Residents", residentService.getAllResidents(pageable), LocalDateTime.now());
    }

    @GetMapping("/search")
    public ApiResponse<List<ResidentResponse>> searchResident(@RequestParam String name){
        return new ApiResponse<>(true, "All results for " + name +" are:", residentService.searchResidents(name), LocalDateTime.now());
    }

    @GetMapping("/aadhar/{aadharNumber}")
    public ApiResponse<ResidentResponse> searchByAadharNumber(@RequestParam String aadharNumber){
        return new ApiResponse<>(true, "Resident fetched", residentService.searchByAadharNumber(aadharNumber), LocalDateTime.now());
    }

    @GetMapping("/{residentId}")
    public ApiResponse<ResidentResponse> getResidentById(@PathVariable UUID residentId){
        return new ApiResponse<>(true, "Resident fetched", residentService.getResidentById(residentId), LocalDateTime.now());
    }
}
