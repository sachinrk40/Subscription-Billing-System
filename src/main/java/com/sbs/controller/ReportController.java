package com.sbs.controller;

import com.sbs.dto.response.DashboardResponse;
import com.sbs.dto.response.ReportResponse;
import com.sbs.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

/*    @GetMapping("/revenue")
    public Double getRevenue() {
        return reportService.getTotalRevenue();
    }

    @GetMapping("/payments/count")
    public long getTotalPayments() {
        return reportService.getTotalPayments();
    }*/


    // 📊 Dashboard summary
    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {
        return reportService.getDashboard();
    }

    // 📈 Monthly revenue chart
    @GetMapping("/monthly-revenue")
    public List<ReportResponse> monthlyRevenue(@RequestParam int year) {
        return reportService.getMonthlyRevenue(year);
    }

}