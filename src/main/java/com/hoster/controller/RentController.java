package com.hoster.controller;

import com.hoster.dto.request.RentRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.RentResponse;
import com.hoster.service.interfaces.RentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

    @GetMapping("/pending")
    public ApiResponse<List<RentResponse>> getPendingRents (){
        return new ApiResponse<>(true, "Pending rents fetched", rentService.getPendingRents(), LocalDateTime.now());
    }

    @GetMapping("/overdue")
    public ApiResponse<List<RentResponse>> getOverdueRents(){
        return new ApiResponse<>(true, "Overdue rents fetched", rentService.getOverdueRents(), LocalDateTime.now());
    }
}
