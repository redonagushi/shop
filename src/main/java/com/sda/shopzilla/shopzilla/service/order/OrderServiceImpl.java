package com.sda.shopzilla.shopzilla.service.order;

import com.sda.shopzilla.shopzilla.entities.Order;
import com.sda.shopzilla.shopzilla.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository clientRepository){
        this.orderRepository = clientRepository;
    }

    @Override
    public List<Order> getFeaturedOrders(){
        return orderRepository.findAll();
    }
}
