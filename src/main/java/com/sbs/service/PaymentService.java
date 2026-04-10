package com.sbs.service;

import com.sbs.dto.request.PaymentRequest;
import com.sbs.dto.response.PaymentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {

    PaymentResponse makePayment(PaymentRequest request);

    Page<PaymentResponse> getPayments(Long invoiceId, Pageable pageable);

    PaymentResponse getPayment(Long id);
}
