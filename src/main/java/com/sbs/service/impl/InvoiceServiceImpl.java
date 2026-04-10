package com.sbs.service.impl;

import com.sbs.dto.response.InvoiceResponse;
import com.sbs.entity.Invoice;
import com.sbs.entity.Subscription;
import com.sbs.enums.PaymentStatus;
import com.sbs.enums.SubscriptionStatus;
import com.sbs.exception.BadRequestException;
import com.sbs.exception.ResourceNotFoundException;
import com.sbs.mapper.InvoiceMapper;
import com.sbs.repository.InvoiceRepository;
import com.sbs.repository.SubscriptionRepository;
import com.sbs.service.InvoiceService;
import com.sbs.specification.InvoiceSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final InvoiceMapper invoiceMapper;

    @Override
    public InvoiceResponse generateInvoice(Long subscriptionId) {

        Subscription sub = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found"));

        if (sub.getStatus() == SubscriptionStatus.CANCELLED) {
            throw new BadRequestException("Cannot generate invoice for canceled subscription");
        }

        Invoice invoice = new Invoice();

        invoice.setSubscription(sub);

        // 🔥 Core Billing Logic
        invoice.setAmount(sub.getPlan().getPrice());

        invoice.setStatus(PaymentStatus.PENDING);
        invoice.setInvoiceDate(LocalDate.now());

        // Due date logic
        invoice.setDueDate(LocalDate.now().plusDays(7));

        invoice.setCreatedAt(LocalDateTime.now());

        return invoiceMapper.toResponse(invoiceRepository.save(invoice));
    }

    @Override
    public Page<InvoiceResponse> getAllInvoices( Long subscriptionId,
                                                 LocalDate startDate,
                                                 LocalDate endDate,
                                                 Pageable pageable) {

        /*Specification<Invoice> spec = Specification
                .where(subscriptionId == null ? null :
                        (root, q, cb) ->
                                cb.equal(root.get("subscription").get("id"), subscriptionId))
                .and(InvoiceSpecification.hasDateBetween(startDate, endDate));*/

        return invoiceRepository.findAll(pageable)
                .map(invoiceMapper::toResponse);
    }

    @Override
    public InvoiceResponse getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + id));

        return invoiceMapper.toResponse(invoice);
    }

    @Override
    public void deleteInvoice(Long id) {

        if (!invoiceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Invoice not found");
        }

        invoiceRepository.deleteById(id);
    }
}
