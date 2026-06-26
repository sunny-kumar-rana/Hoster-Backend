package com.hoster.controller;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.RentResponse;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.entity.Resident;
import com.hoster.service.interfaces.RentService;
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
@RequestMapping("/api/rents")
@RequiredArgsConstructor
@Tag(name = "Rent Controller", description = "Operations related to Rents")
public class RentController {
    private final RentService rentService;

    @Operation(summary = "Create Rent", description = "Creates a new Rent in the system")
    @PostMapping
    public ApiResponse<RentResponse> createRent(@Valid @RequestBody RentRequest request){
        return new ApiResponse<>(true, "Rent Created", rentService.createRent(request), LocalDateTime.now());
    }

    @Operation(summary = "Pay Rent", description = "marks a rent Paid")
    @PostMapping("/{rentId}/pay")
    public ApiResponse<RentResponse> payRent(@PathVariable UUID rentId){
        return new ApiResponse<>(true, "Rent Paid", rentService.payRent(rentId), LocalDateTime.now());
    }

    @Operation(summary = "Get Rents by Resident ID", description = "fetches rents by a Resident's ID")
    @GetMapping("/residents/{residentId}")
    public ApiResponse<List<RentResponse>> getRentsByResidentId(@RequestParam UUID residentId){
        return new ApiResponse<>(true, "All rents for Resident fetched", rentService.getRentsByResident(residentId), LocalDateTime.now());
    }

    @Operation(summary = "Get Pending Rents", description = "fetches all the pending rents")
    @GetMapping("/pending")
    public ApiResponse<Page<RentResponse>> getPendingRents (@PageableDefault(size = 10)Pageable pageable){
        return new ApiResponse<>(true, "Pending rents fetched", rentService.getPendingRents(pageable), LocalDateTime.now());
    }

    @Operation(summary = "Get Overdue Rents", description = "fetches all the Overdue Rents")
    @GetMapping("/overdue")
    public ApiResponse<Page<RentResponse>> getOverdueRents(@PageableDefault(size = 10) Pageable pageable){
        return new ApiResponse<>(true, "Overdue rents fetched", rentService.getOverdueRents(pageable), LocalDateTime.now());
    }
}
