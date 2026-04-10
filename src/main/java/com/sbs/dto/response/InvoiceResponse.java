package com.sbs.dto.response;

import com.sbs.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceResponse {

    private Long id;

    private Long subscriptionId;
    private String customerName;

    private Double amount;
    private PaymentStatus status;

    private LocalDate invoiceDate;
    private LocalDate dueDate;

}