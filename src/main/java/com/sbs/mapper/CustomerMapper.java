package com.sbs.mapper;

import com.sbs.dto.request.CustomerRequest;
import com.sbs.dto.response.CustomerResponse;
import com.sbs.entity.Customer;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CustomerMapper {

//    CustomerRequest(DTO) to Customer(Entity)
    public Customer toEntity(CustomerRequest customerRequest) {
        return Customer.builder()
                .name(customerRequest.getName())
                .email(customerRequest.getEmail())
                .phone(customerRequest.getPhone())
                .build();
    }

//    Customer(Entity) to CustomerResponse(DTO)
    public CustomerResponse toResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .build();
    }

    public void updateEntity(Customer c, CustomerRequest request) {
        c.setName(request.getName());
        c.setEmail(request.getEmail());
        c.setPhone(request.getPhone());
        c.setUpdatedAt(LocalDateTime.now());
    }

}
