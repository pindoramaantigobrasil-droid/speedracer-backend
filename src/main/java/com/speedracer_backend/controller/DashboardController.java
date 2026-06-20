package com.speedracer_backend.controller;

import com.speedracer_backend.dto.DashboardDTO;
import com.speedracer_backend.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@Tag(
        name = "Dashboard",
        description = "Estatísticas da concessionária"
)
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Operation(summary = "Obter estatísticas gerais da concessionária")
    @GetMapping
    public DashboardDTO obterEstatisticas() {
        return dashboardService.obterEstatisticas();
    }
}