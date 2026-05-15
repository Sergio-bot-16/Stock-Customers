package com.example.response.controller;

import com.example.response.model.response.CustomerResponse;
import com.example.response.model.response.OrderWithCustomerResponse;
import com.example.response.model.response.ProductResponse;
import com.example.response.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    private ICustomerService ICustomerService;

    @GetMapping("/customers")
    public ResponseEntity<List<CustomerResponse>> getCustomers() {
        List<CustomerResponse> customers = ICustomerService.getCustomer();
        return ResponseEntity.ok(customers);
    }
    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Integer id) {
        CustomerResponse customer = ICustomerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

    @GetMapping("/{id}/products")
    public List<ProductResponse> getCustomerProducts(@PathVariable Integer id) {
        return ICustomerService.getProductsByCustomerId(id);
    }
    @GetMapping("/orders/filter")
    public ResponseEntity<List<OrderWithCustomerResponse>> getOrdersByRange(
            @RequestParam String start,
            @RequestParam String end) {

        List<OrderWithCustomerResponse> orders = ICustomerService.getOrdersByDateRange(start, end);
        return ResponseEntity.ok(orders);
    }
    @GetMapping("/customers/high-value")
    public ResponseEntity<List<CustomerResponse>> getHighValueCustomers(@RequestParam BigDecimal minAmount) {
        List<CustomerResponse> customers = ICustomerService.getCustomersByMinOrderAmount(minAmount);
        return ResponseEntity.ok(customers);
    }
}
