package com.hoster.controller;

import com.hoster.dto.request.OccupancyRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.OccupancyResponse;
import com.hoster.service.interfaces.OccupancyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/occupancies")
@RequiredArgsConstructor
public class OccupancyController {
    private final OccupancyService occupancyService;

    @PostMapping("/check-in")
    public ApiResponse<OccupancyResponse> checkIn(@Valid @RequestBody OccupancyRequest request){
        return new ApiResponse<>(true, "Resident checked in", occupancyService.checkIn(request), LocalDateTime.now());
    }

    @PostMapping("/check-out/{occupancyId}")
    public ApiResponse<OccupancyResponse> checkOut (@PathVariable UUID occupancyId){
        return new ApiResponse<>(true, "Resident checked out", occupancyService.checkOut(occupancyId), LocalDateTime.now());
    }

    @GetMapping("/active")
    public ApiResponse<List<OccupancyResponse>> getActiveOccupancy(){
        return new ApiResponse<>(true, "Active occupancy fetched", occupancyService.getActiveOccupancies(), LocalDateTime.now());
    }
    @GetMapping("/{occupancyId}")
    public ApiResponse<OccupancyResponse> getOccupancyById(@PathVariable UUID occupancyId){
        return new ApiResponse<>(true, "Occupancy fetched", occupancyService.getOccupancyById(occupancyId), LocalDateTime.now());
    }
}
