package com.sbs.dto.response;

import com.sbs.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentResponse {

    private Long id;

    private Long invoiceId;
    private Double amount;

    private PaymentStatus status;
    private LocalDateTime paymentDate;

}
