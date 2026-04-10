package com.sbs.repository;

import com.sbs.entity.Payment;
import com.sbs.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface PaymentRepository extends JpaRepository<Payment, Long>,
        JpaSpecificationExecutor<Payment> {

//    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);

    @Query("SELECT p FROM Payment p WHERE p.invoice.id = :invoiceId")
    Page<Payment> findByInvoiceId(Long invoiceId, Pageable pageable);

//    @Query("SELECT SUM(p.amount) FROM Payment p")
//    Double getTotalRevenue();
//
//    @Query("SELECT COUNT(p) FROM Payment p")
//    long getTotalPayments();

}