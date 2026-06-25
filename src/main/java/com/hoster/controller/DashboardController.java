package com.hoster.controller;

import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.DashboardResponse;
import com.hoster.service.interfaces.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping
    public ApiResponse<DashboardResponse> getDashboard(){
        return new ApiResponse<>(true, "Dashboard fetched", dashboardService.getDashboard(), LocalDateTime.now());
    }
}
