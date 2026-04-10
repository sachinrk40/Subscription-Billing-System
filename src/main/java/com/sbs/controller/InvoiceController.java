package com.sbs.controller;

import com.sbs.dto.response.InvoiceResponse;
import com.sbs.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    public InvoiceResponse generateInvoice(@RequestParam Long subscriptionId) {
        return invoiceService.generateInvoice(subscriptionId);
    }

    @GetMapping
    public Page<InvoiceResponse> getAllInvoices(@RequestParam(required = false) Long subscriptionId,
                                                @RequestParam(required = false) LocalDate startDate,
                                                @RequestParam(required = false) LocalDate endDate,
                                                Pageable pageable) {
        return invoiceService.getAllInvoices(subscriptionId, startDate, endDate, pageable);
    }

    @GetMapping("/{id}")
    public InvoiceResponse getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        invoiceService.deleteInvoice(id);
        return "Invoice deleted successfully";
    }
}
