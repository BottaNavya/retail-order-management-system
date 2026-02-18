package com.klu.retailordermanagementsystem.repository;

import com.klu.retailordermanagementsystem.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
