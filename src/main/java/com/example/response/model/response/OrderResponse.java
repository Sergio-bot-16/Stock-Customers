package com.example.response.model.response;

import lombok.*;

import java.math.BigDecimal;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderResponse {
    private Integer id;
    private String orderDate;
    private BigDecimal total;
}