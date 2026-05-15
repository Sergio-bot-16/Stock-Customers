package com.example.response.repository;

import com.example.response.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface ICustomerRepository extends JpaRepository<Customer, Integer> {

    @Query("SELECT DISTINCT c FROM Customer c JOIN c.orders o WHERE o.total > :amount")
    List<Customer> findCustomersWithHighValueOrders(@Param("amount") BigDecimal amount);
}