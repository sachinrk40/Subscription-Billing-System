package com.sbs.controller;

import com.sbs.dto.request.PaymentRequest;
import com.sbs.dto.response.PaymentResponse;
import com.sbs.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse makePayment(@Valid @RequestBody PaymentRequest request) {
        return paymentService.makePayment(request);
    }

    @GetMapping
    public Page<PaymentResponse> getPayments(@RequestParam(required = false) Long invoiceId,
                                             Pageable pageable) {
        return paymentService.getPayments(invoiceId, pageable);
    }

    @GetMapping("/{id}")
    public PaymentResponse getPayment(@PathVariable Long id) {
        return paymentService.getPayment(id);
    }
}
