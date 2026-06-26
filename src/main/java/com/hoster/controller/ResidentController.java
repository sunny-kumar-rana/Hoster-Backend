package com.hoster.controller;

import com.hoster.dto.request.ResidentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.service.interfaces.ResidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Resident Controller", description = "Operations related to Hostel Residents")
public class ResidentController {
    private final ResidentService residentService;

    @Operation(summary = "Create Resident", description = "create a new Resident in the system")
    @PostMapping
    public ApiResponse<ResidentResponse> createResident(@Valid @RequestBody ResidentRequest request){
        return new ApiResponse<>(true, "Resident created", residentService.createResident(request), LocalDateTime.now());
    }

    @Operation(summary = "get all Residents", description = "fetches all the residents in the system")
    @GetMapping
    public ApiResponse<Page<ResidentResponse>> getAllResidents(@PageableDefault(size = 10) Pageable pageable){
        return new ApiResponse<>(true, "Fetched all Residents", residentService.getAllResidents(pageable), LocalDateTime.now());
    }

    @Operation(summary = "Search Resident", description = "finds a resident by name")
    @GetMapping("/search")
    public ApiResponse<List<ResidentResponse>> searchResident(@RequestParam String name){
        return new ApiResponse<>(true, "All results for " + name +" are:", residentService.searchResidents(name), LocalDateTime.now());
    }

    @Operation(summary = "Search By Aadhar Number", description = "fetches a Resident by their aadhar number")
    @GetMapping("/aadhar/{aadharNumber}")
    public ApiResponse<ResidentResponse> searchByAadharNumber(@RequestParam String aadharNumber){
        return new ApiResponse<>(true, "Resident fetched", residentService.searchByAadharNumber(aadharNumber), LocalDateTime.now());
    }

    @Operation(summary = "Get Resident By Id", description = "fetches a Resident by thier unique id")
    @GetMapping("/{residentId}")
    public ApiResponse<ResidentResponse> getResidentById(@PathVariable UUID residentId){
        return new ApiResponse<>(true, "Resident fetched", residentService.getResidentById(residentId), LocalDateTime.now());
    }
}
