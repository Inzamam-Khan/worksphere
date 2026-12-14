package com.worksphere.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worksphere.dto.ApiResponse;
import com.worksphere.dto.AppInfoResponse;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "WorkSphere backend is ... healthy";
    }

    @GetMapping("/app-info")
    public ResponseEntity<ApiResponse<AppInfoResponse>> appInfo() {

        AppInfoResponse appInfo = new AppInfoResponse(
                "WorkSphere API",
                "0.1.0",
                "development"
        );

        ApiResponse<AppInfoResponse> response = new ApiResponse<>(
                        true,
                        "Application information retrieved successfully",
                        appInfo
                );

        return ResponseEntity.ok(response);
    }
}
