package com.example.curso.repositories;

import com.example.curso.entities.OrderItem;
import com.example.curso.entities.pk.OrderItemPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {
}