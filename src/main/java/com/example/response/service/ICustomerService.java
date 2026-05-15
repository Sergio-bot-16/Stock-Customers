package com.example.response.service;

import com.example.response.model.response.CustomerResponse;
import com.example.response.model.response.OrderWithCustomerResponse;
import com.example.response.model.response.ProductResponse;

import java.math.BigDecimal;
import java.util.List;

public interface ICustomerService {

    List<CustomerResponse> getCustomer();

    CustomerResponse getCustomerById(Integer id);

    List<ProductResponse> getProductsByCustomerId(Integer customerId);

    List<OrderWithCustomerResponse> getOrdersByDateRange(String startDate, String endDate);

    List<CustomerResponse> getCustomersByMinOrderAmount(BigDecimal amount);
}
