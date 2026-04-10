package com.sbs.dto.request;

import com.sbs.enums.SubscriptionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private Long planId;

    @NotNull
    private SubscriptionStatus status;

}
