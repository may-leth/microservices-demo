package com.example.order_service.controller;

import com.example.order_service.Service.OrderService;
import com.example.order_service.client.UserClient;
import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Order order) {
        return orderService.createOrder(order);
    }
}
