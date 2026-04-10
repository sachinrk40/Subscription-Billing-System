package com.sbs.dto.response;

import com.sbs.enums.SubscriptionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionResponse {

    private Long id;
    private Long customerId;
    private String customerName;

    private Long planId;
    private String planName;

    private SubscriptionStatus status;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
