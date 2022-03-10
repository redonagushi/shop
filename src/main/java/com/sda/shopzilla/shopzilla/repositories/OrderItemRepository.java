package com.sda.shopzilla.shopzilla.repositories;

import com.sda.shopzilla.shopzilla.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {
}
