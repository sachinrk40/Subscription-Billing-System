package com.sbs.specification;

// BONUS: Specification Support (Dynamic Filtering)

import com.sbs.entity.Invoice;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class InvoiceSpecification {

    public static Specification<Invoice> hasDateBetween(LocalDate start, LocalDate end) {
        return (root, query, cb) -> {
            if (start == null || end == null) return null;
            return cb.between(root.get("invoiceDate"), start, end);
        };
    }
}
