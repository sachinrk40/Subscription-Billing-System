package com.sbs.mapper;

import com.sbs.dto.response.InvoiceResponse;
import com.sbs.entity.Invoice;
import org.springframework.stereotype.Component;

@Component
public class InvoiceMapper {

//    Invoice(entity) to InvoiceResponse(dto)
    public InvoiceResponse toResponse(Invoice invoice) {
        return InvoiceResponse.builder()
                .id(invoice.getId())
                .subscriptionId(invoice.getSubscription().getId())
                .customerName(invoice.getSubscription().getCustomer().getName())

                .amount(invoice.getAmount())
                .status(invoice.getStatus())
                .invoiceDate(invoice.getInvoiceDate())
                .dueDate(invoice.getDueDate())

                .build();
    }
}
