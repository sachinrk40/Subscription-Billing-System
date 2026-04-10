package com.sbs.service.impl;

import com.sbs.dto.request.PaymentRequest;
import com.sbs.dto.response.PaymentResponse;
import com.sbs.entity.Invoice;
import com.sbs.entity.Payment;
import com.sbs.enums.PaymentStatus;
import com.sbs.exception.BadRequestException;
import com.sbs.exception.ResourceNotFoundException;
import com.sbs.mapper.PaymentMapper;
import com.sbs.repository.InvoiceRepository;
import com.sbs.repository.PaymentRepository;
import com.sbs.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentMapper paymentMapper;

    @Override
    public PaymentResponse makePayment(PaymentRequest request) {

        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));

        // ❌ Prevent double payment
        if (invoice.getStatus() == PaymentStatus.SUCCESS) {
            throw new BadRequestException("Invoice already paid");
        }

        // ❌ Validate amount
        if (!invoice.getAmount().equals(request.getAmount())) {
            throw new BadRequestException("Invalid payment amount");
        }

        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setCreatedAt(LocalDateTime.now());

        // 🔥 IMPORTANT: Update invoice status
        invoice.setStatus(PaymentStatus.PAID);
        invoice.setUpdatedAt(LocalDateTime.now());

        invoiceRepository.save(invoice);

        return paymentMapper.toResponse(paymentRepository.save(payment));
    }

    @Override
    public Page<PaymentResponse> getPayments(Long invoiceId, Pageable pageable) {

        Page<Payment> payments;

        if (invoiceId != null) {
            payments = paymentRepository.findByInvoiceId(invoiceId, pageable);
        } else {
            payments = paymentRepository.findAll(pageable);
        }

        return payments.map(paymentMapper::toResponse);
    }

    @Override
    public PaymentResponse getPayment(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        return paymentMapper.toResponse(payment);
    }

}
