package com.sbs.service;

import com.sbs.dto.response.DashboardResponse;
import com.sbs.dto.response.ReportResponse;

import java.util.List;

public interface ReportService {

/*    Double getTotalRevenue();

    long getTotalPayments();

    DashboardResponse getDashboard();*/

//    For DashboardResponse
    DashboardResponse getDashboard();

    List<ReportResponse> getMonthlyRevenue(int year);

}
