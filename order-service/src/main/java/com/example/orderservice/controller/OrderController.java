package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderItem;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @GetMapping("/by-user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable String userId) {
        // Заглушка данных для демонстрации
        if ("1".equals(userId)) {
            OrderItem item1 = new OrderItem("Ноутбук", 1, 50000);
            OrderItem item2 = new OrderItem("Мышь", 2, 1500);
            Order order1 = new Order("101", "1", 53000, "RUB", Arrays.asList(item1, item2));

            OrderItem item3 = new OrderItem("Клавиатура", 1, 3000);
            Order order2 = new Order("102", "1", 3000, "RUB", Arrays.asList(item3));

            return Arrays.asList(order1, order2);
        } else if ("2".equals(userId)) {
            OrderItem item1 = new OrderItem("Смартфон", 1, 25000);
            Order order1 = new Order("201", "2", 25000, "RUB", Arrays.asList(item1));
            return Arrays.asList(order1);
        }
        return Arrays.asList();
    }
}