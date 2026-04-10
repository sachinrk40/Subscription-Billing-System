package com.sbs.service.impl;

import com.sbs.dto.response.DashboardResponse;
import com.sbs.dto.response.ReportResponse;
import com.sbs.repository.CustomerRepository;
import com.sbs.repository.InvoiceRepository;
import com.sbs.repository.PaymentRepository;
import com.sbs.repository.SubscriptionRepository;
import com.sbs.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;

    private final CustomerRepository customerRepository;
    private final SubscriptionRepository subscriptionRepository;

/*    @Override
    public Double getTotalRevenue() {
        return invoiceRepository.findAll()
                .stream()
                .filter(Invoice.class::isInstance)
                .mapToDouble(Invoice::getAmount)
                .sum();
    }

    @Override
    public long getTotalPayments() {
        return paymentRepository.count();
    }*/

    @Override
    public DashboardResponse getDashboard() {
        DashboardResponse res = new DashboardResponse();

        res.setTotalCustomers(customerRepository.countCustomers());
        res.setTotalSubscriptions(subscriptionRepository.count());
        res.setActiveSubscriptions(subscriptionRepository.countActiveSubscriptions());

        res.setTotalRevenue(invoiceRepository.getTotalRevenue());

        LocalDate now = LocalDate.now();
        res.setMonthlyRevenue(
                invoiceRepository.getMonthlyRevenue(now.getMonthValue(), now.getYear())
        );

        res.setTotalInvoices(invoiceRepository.countInvoices());
        res.setPaidInvoices(invoiceRepository.countPaidInvoices());

        return res;
    }

    @Override
    public List<ReportResponse> getMonthlyRevenue(int year) {

        List<ReportResponse> list = new ArrayList<>();

        for (int month = 1; month <= 12; month++) {

            Double revenue = invoiceRepository.getMonthlyRevenue(month, year);

            String label = Month.of(month).name(); // JANUARY...

            list.add(new ReportResponse(label, revenue));
        }

        return list;
    }
}
