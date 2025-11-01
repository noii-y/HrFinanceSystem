package com.noy.hr.finance.dashboard.controller;

import com.noy.hr.finance.dashboard.dto.DashboardOverviewDTO;
import com.noy.hr.finance.dashboard.dto.RecentActionDTO;
import com.noy.hr.finance.dashboard.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/overview")
    public DashboardOverviewDTO getOverview() {
        return dashboardService.getOverview();
    }

    @GetMapping("/recent-actions")
    public List<RecentActionDTO> recentActions(@RequestParam(defaultValue = "10") int limit) {
        return dashboardService.getRecentActions(limit);
    }
}