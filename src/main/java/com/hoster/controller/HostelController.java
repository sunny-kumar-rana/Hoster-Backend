package com.hoster.controller;

import com.hoster.dto.request.HostelRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.HostelResponse;
import com.hoster.service.interfaces.HostelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/hostels")
@RequiredArgsConstructor
@Tag(name = "Hostel Controller", description = "Operations related to Hostels")
public class HostelController {
    private final HostelService hostelService;

    @Operation(summary = "Create Hostel", description = "Creates a new Hostel in the System")
    @PostMapping
    public ApiResponse<HostelResponse> createHostel(@Valid @RequestBody HostelRequest request){
        HostelResponse response = hostelService.createHostel(request);

        return new ApiResponse<>(true, "Hostel created successfully", response, LocalDateTime.now());
    }

    @Operation(summary = "Get all Hostels", description = "fetches All Hostels")
    @GetMapping
    public ApiResponse<List<HostelResponse>> getAllHostels(){
        List<HostelResponse> responses = hostelService.getAllHostels();

        return new ApiResponse<>(true, "All Hostels fetched", responses, LocalDateTime.now());
    }

    @Operation(summary = "Get Hostel", description = "Finds a Hostel by their ID")
    @GetMapping("/{hostelId}")
    public ApiResponse<HostelResponse> getHostel(@PathVariable UUID hostelId){
        HostelResponse response = hostelService.getHostelById(hostelId);

        return new ApiResponse<>(true, "Hostel fetched", response, LocalDateTime.now());
    }
}
