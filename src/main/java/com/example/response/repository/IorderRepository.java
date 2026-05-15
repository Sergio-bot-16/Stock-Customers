package com.example.response.repository;

import com.example.response.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface IorderRepository extends JpaRepository<Order, Integer> {
    // Busca órdenes entre dos fechas (inclusive)
    List<Order> findByOrderDateBetween(LocalDateTime start, LocalDateTime end);
}