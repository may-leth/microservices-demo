package com.example.order_service.Service;

import com.example.order_service.client.UserClient;
import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserClient userClient;

    public OrderService(OrderRepository orderRepository, UserClient userClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
    }

    public Map<String, Object> createOrder(Order order) {
        Order savedOrder = orderRepository.save(order);
        Map<String, Object> user = userClient.getUserById(order.getUserId());

        Map<String, Object> response = new HashMap<>();
        response.put("order", savedOrder);
        response.put("user", user);

        return response;
    }
}
