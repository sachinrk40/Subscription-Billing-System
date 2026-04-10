package com.sbs.repository;

import com.sbs.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Page<Customer> findByNameContainingIgnoreCase(String name, Pageable pageable);

    boolean existsByEmail(String email);

    //    For DashboardResponse
    @Query("SELECT COUNT(c) FROM Customer c")
    Long countCustomers();
}
