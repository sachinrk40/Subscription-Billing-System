package com.sbs.dto.response;

import lombok.Data;

@Data
public class DashboardResponse {

    private Long totalCustomers;
    private Long totalSubscriptions;
    private Long activeSubscriptions;

    private Double totalRevenue;
    private Double monthlyRevenue;

    private Long totalInvoices;
    private Long paidInvoices;

}