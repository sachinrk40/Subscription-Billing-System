package com.sbs.service;

import com.sbs.dto.response.InvoiceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface InvoiceService {

    InvoiceResponse generateInvoice(Long subscriptionId);

    Page<InvoiceResponse> getAllInvoices(Long subscriptionId,
                                         LocalDate startDate,
                                         LocalDate endDate,
                                         Pageable pageable);

    InvoiceResponse getInvoiceById(Long id);

    void deleteInvoice(Long id);

}
