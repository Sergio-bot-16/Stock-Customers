package com.example.response.model.response;

import lombok.*;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderWithCustomerResponse {
    private Integer orderId;
    private String orderDate;
    private BigDecimal total;
    private Integer customerId;
    private String customerName;
    private String customerEmail;
}