package com.example.userservice.controller;

import com.example.userservice.model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{userId}")
    public User getUser(@PathVariable String userId) {
        // Заглушка данных для демонстрации
        if ("1".equals(userId)) {
            return new User("1", "Иван Иванов", "Москва, ул. Ленина, 1", "+79991234567", "ivan@example.com");
        } else if ("2".equals(userId)) {
            return new User("2", "Петр Петров", "Санкт-Петербург, Невский пр., 10", "+79997654321", "petr@example.com");
        }
        return null;
    }
}