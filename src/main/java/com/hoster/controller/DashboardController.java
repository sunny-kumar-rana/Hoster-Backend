package com.hoster.controller;

import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.DashboardResponse;
import com.hoster.service.interfaces.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard Controller", description = "Operations related to Dashboard")
public class DashboardController {
    private final DashboardService dashboardService;

    @Operation(summary = "Get Dashboard", description = "fetches the Dashboard data")
    @GetMapping
    public ApiResponse<DashboardResponse> getDashboard(){
        return new ApiResponse<>(true, "Dashboard fetched", dashboardService.getDashboard(), LocalDateTime.now());
    }
}
