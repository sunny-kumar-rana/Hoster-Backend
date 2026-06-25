package com.hoster.controller;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.RentResponse;
import com.hoster.dto.response.ResidentResponse;
import com.hoster.entity.Resident;
import com.hoster.service.interfaces.RentService;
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
public class RentController {
    private final RentService rentService;

    @PostMapping
    public ApiResponse<RentResponse> createRent(@Valid @RequestBody RentRequest request){
        return new ApiResponse<>(true, "Rent Created", rentService.createRent(request), LocalDateTime.now());
    }

    @PostMapping("/{rentId}/pay")
    public ApiResponse<RentResponse> payRent(@PathVariable UUID rentId){
        return new ApiResponse<>(true, "Rent Paid", rentService.payRent(rentId), LocalDateTime.now());
    }

    @GetMapping("/residents/{residentId}")
    public ApiResponse<List<RentResponse>> getRentsByResidentId(@RequestParam UUID residentId){
        return new ApiResponse<>(true, "All rents for Resident fetched", rentService.getRentsByResident(residentId), LocalDateTime.now());
    }

    @GetMapping("/pending")
    public ApiResponse<Page<RentResponse>> getPendingRents (@PageableDefault(size = 10)Pageable pageable){
        return new ApiResponse<>(true, "Pending rents fetched", rentService.getPendingRents(pageable), LocalDateTime.now());
    }

    @GetMapping("/overdue")
    public ApiResponse<Page<RentResponse>> getOverdueRents(@PageableDefault(size = 10) Pageable pageable){
        return new ApiResponse<>(true, "Overdue rents fetched", rentService.getOverdueRents(pageable), LocalDateTime.now());
    }
}
