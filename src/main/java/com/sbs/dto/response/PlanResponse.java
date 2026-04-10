package com.sbs.dto.response;

import com.sbs.enums.BillingCycle;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlanResponse {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private BillingCycle billingCycle;

}
