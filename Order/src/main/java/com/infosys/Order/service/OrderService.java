package com.infosys.Order.service;

import com.infosys.Order.entity.Order;
import com.infosys.Order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }


     public Order createOrder(Order order){
        return orderRepository.save(order);
     }
    public List<Order> getOrdersByUserId(Long userId){
         return  orderRepository.findByUserId(userId);
    }
}
