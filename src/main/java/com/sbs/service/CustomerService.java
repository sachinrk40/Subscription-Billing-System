package com.sbs.service;

import com.sbs.dto.request.CustomerRequest;
import com.sbs.dto.response.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    Page<CustomerResponse> searchCustomers(String name, Pageable pageable);

    CustomerResponse getCustomer(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);

}
