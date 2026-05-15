package com.example.response.service.Imp;

import com.example.response.entity.Customer;
import com.example.response.entity.Order;
import com.example.response.entity.Product;
import com.example.response.model.response.CustomerResponse;
import com.example.response.model.response.OrderWithCustomerResponse;
import com.example.response.model.response.ProductResponse;
import com.example.response.repository.ICustomerRepository;
import com.example.response.repository.IorderRepository;
import com.example.response.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.response.model.response.OrderResponse;

import org.springframework.stereotype.Service;


@Service
public class CustomerServiceImp implements ICustomerService{
    //Inyectando el repositorio
    @Autowired
    private ICustomerRepository ICustomerRepository;
    @Autowired
    private IorderRepository orderRepository;

    @Override
    public List<CustomerResponse> getCustomer() {
        List <CustomerResponse> response = new ArrayList<>();
        List <Customer> customers = ICustomerRepository.findAll();
        for (Customer c : customers){
            CustomerResponse r = new CustomerResponse();
            List <OrderResponse> orderResponses = new ArrayList<>();
            r.setId(c.getId());
            r.setName(c.getName());
            r.setEmail(c.getEmail());
            for (Order o : c.getOrders()){
                OrderResponse orderResponse = new OrderResponse();
                orderResponse.setId(o.getId());
                orderResponse.setOrderDate(o.getOrderDate().toString());
                orderResponse.setTotal(o.getTotal());
                orderResponses.add(orderResponse);
            }
            r.setOrders(orderResponses);
            response.add(r);
        }
        return response;
    }


    @Override
    public List<ProductResponse> getProductsByCustomerId(Integer customerId) {
        Customer customer = ICustomerRepository.findById(customerId).orElse(null);
        if (customer == null || customer.getOrders() == null){
            return  new ArrayList<>();
        }
        List<ProductResponse> productList = new ArrayList<>();
        for (Order o : customer.getOrders()){
            if (o.getProduct() != null){
                Product p = o.getProduct();
                ProductResponse pr = ProductResponse.builder()
                        .id(p.getId())
                        .name(p.getName())
                        .price(p.getPrice())
                        .build();
                productList.add(pr);
            }
        }
        return productList;
    }

    @Override
    public List<OrderWithCustomerResponse> getOrdersByDateRange(String startDate, String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<Order> orders = orderRepository.findByOrderDateBetween(start, end);
        List<OrderWithCustomerResponse> response = new ArrayList<>();
        for (Order o : orders) {
            OrderWithCustomerResponse dto = OrderWithCustomerResponse.builder()
                    .orderId(o.getId())
                    .orderDate(o.getOrderDate().toString())
                    .total(o.getTotal())
                    .customerId(o.getCustomer().getId())
                    .customerName(o.getCustomer().getName())
                    .customerEmail(o.getCustomer().getEmail())
                    .build();
            response.add(dto);
        }
        return response;
    }

    @Override
    public List<CustomerResponse> getCustomersByMinOrderAmount(BigDecimal amount) {
        List<Customer> customers = ICustomerRepository.findCustomersWithHighValueOrders(amount);
        List<CustomerResponse> response = new ArrayList<>();
        for (Customer c : customers) {
            CustomerResponse dto = new CustomerResponse();
            dto.setId(c.getId());
            dto.setName(c.getName());
            dto.setEmail(c.getEmail());
            dto.setOrders(new ArrayList<>());
            response.add(dto);
        }
        return response;
    }
    @Override
    public CustomerResponse getCustomerById(Integer id) {
        Customer customer = ICustomerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el cliente con ID: " + id));
        CustomerResponse response = new CustomerResponse();
        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setEmail(customer.getEmail());
        List<OrderResponse> orderResponses = new ArrayList<>();
        if (customer.getOrders() != null) {
            for (Order o : customer.getOrders()) {
                OrderResponse or = new OrderResponse();
                or.setId(o.getId());
                or.setTotal(o.getTotal());
                or.setOrderDate(o.getOrderDate().toString());
                orderResponses.add(or);
            }
        }
        response.setOrders(orderResponses);

        return response;
    }
}
