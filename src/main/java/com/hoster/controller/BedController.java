package com.hoster.controller;

import com.hoster.dto.request.BedRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.BedResponse;
import com.hoster.service.interfaces.BedService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/beds")
public class BedController {
    private final BedService bedService;

    @PostMapping
    public ApiResponse<BedResponse> createBed(@Valid @RequestBody BedRequest request){
        return new ApiResponse<>(true, "Bed created successfully", bedService.createBed(request), LocalDateTime.now());
    }

    @GetMapping
    public ApiResponse<List<BedResponse>> getAllBeds(){
        return new ApiResponse<>(true, "All beds fetched", bedService.getAllBeds(), LocalDateTime.now());
    }

    @GetMapping("/{bedId}")
    public ApiResponse<BedResponse> getBedById(@PathVariable UUID bedId){
        return new ApiResponse<>(true, "Bed fetched", bedService.getBedById(bedId), LocalDateTime.now());
    }
}
