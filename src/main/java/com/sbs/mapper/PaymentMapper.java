package com.sbs.mapper;

import com.sbs.dto.response.PaymentResponse;
import com.sbs.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

//    Payment(Entity) to PaymentResponse(DTO)
    public PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .invoiceId(payment.getInvoice().getId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentDate(payment.getPaymentDate())
                .build();
    }
}
