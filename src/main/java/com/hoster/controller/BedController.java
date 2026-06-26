package com.hoster.controller;

import com.hoster.dto.request.BedRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.BedResponse;
import com.hoster.service.interfaces.BedService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/beds")
@Tag(name = "Bed Controller", description = "Operations related to Beds in the room")
public class BedController {
    private final BedService bedService;

    @Operation(summary = "Create Bed", description = "creates a new Bed in Room")
    @PostMapping
    public ApiResponse<BedResponse> createBed(@Valid @RequestBody BedRequest request){
        return new ApiResponse<>(true, "Bed created successfully", bedService.createBed(request), LocalDateTime.now());
    }

    @Operation(summary = "Get All Beds", description = "fetches all the beds from hostels")
    @GetMapping
    public ApiResponse<List<BedResponse>> getAllBeds(){
        return new ApiResponse<>(true, "All beds fetched", bedService.getAllBeds(), LocalDateTime.now());
    }

    @Operation(summary = "Get Bed By ID", description = "fetches a Bed by it's ID")
    @GetMapping("/{bedId}")
    public ApiResponse<BedResponse> getBedById(@PathVariable UUID bedId){
        return new ApiResponse<>(true, "Bed fetched", bedService.getBedById(bedId), LocalDateTime.now());
    }
}
