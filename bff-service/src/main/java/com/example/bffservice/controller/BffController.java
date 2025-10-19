package com.example.bffservice.controller;

import com.example.bffservice.model.UserProfile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final WebClient webClient;

    public BffController(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    @GetMapping("/user/{userId}")
    public Mono<ResponseEntity<?>> getUserProfile(@PathVariable String userId) {
        // Получаем данные о пользователе
        Mono<Map> userMono = webClient.get()
                .uri("http://localhost:8081/api/users/{userId}", userId)
                .retrieve()
                .bodyToMono(Map.class);

        // Получаем данные о заказах
        Mono<List> ordersMono = webClient.get()
                .uri("http://localhost:8082/api/orders/by-user/{userId}", userId)
                .retrieve()
                .bodyToMono(List.class);

        // Агрегируем данные
        return Mono.zip(userMono, ordersMono)
                .map(tuple -> {
                    Map userData = tuple.getT1();
                    List ordersData = tuple.getT2();

                    if (userData == null) {
                        return ResponseEntity.notFound().build();
                    }

                    UserProfile userProfile = new UserProfile();
                    userProfile.setUserId(userId);
                    userProfile.setFullName((String) userData.get("fullName"));
                    userProfile.setDeliveryAddress((String) userData.get("deliveryAddress"));
                    userProfile.setPhoneNumber((String) userData.get("phoneNumber"));
                    userProfile.setEmail((String) userData.get("email"));
                    userProfile.setOrders(ordersData);

                    return ResponseEntity.ok(userProfile);
                })
                .onErrorReturn(ResponseEntity.internalServerError().build());
    }
}