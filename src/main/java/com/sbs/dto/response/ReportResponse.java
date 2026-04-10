package com.sbs.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportResponse {

    private String label;   // e.g., "Jan", "Feb"
    private Double value;   // revenue

}
