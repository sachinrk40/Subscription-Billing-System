package com.sbs.repository;

import com.sbs.entity.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>,
        JpaSpecificationExecutor<Invoice> {

//    Page<Invoice> findByPaid(boolean paid, Pageable pageable);

    @Query("SELECT i FROM Invoice i WHERE i.subscription.id = :subscriptionId")
    Page<Invoice> findBySubscriptionId(Long subscriptionId, Pageable pageable);

//    @Query("SELECT COALESCE(SUM(i.amount), 0) FROM Invoice i WHERE i.status = 'PAID'")
    @Query("SELECT SUM(i.amount) FROM Invoice i")
    Double getTotalRevenue();


//    For DashboardResponse
    @Query("SELECT COUNT(i) FROM Invoice i")
    Long countInvoices();

    @Query("SELECT COUNT(i) FROM Invoice i WHERE i.status = 'PAID'")
    Long countPaidInvoices();

    @Query("""
    SELECT COALESCE(SUM(i.amount), 0)
    FROM Invoice i
    WHERE i.status = 'PAID'
    AND MONTH(i.invoiceDate) = :month
    AND YEAR(i.invoiceDate) = :year
    """)
    Double getMonthlyRevenue(int month, int year);

}
