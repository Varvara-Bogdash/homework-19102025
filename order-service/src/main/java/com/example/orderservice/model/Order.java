package com.example.orderservice.model;

import java.util.List;

public class Order {
    private String id;
    private String userId;
    private double amount;
    private String currency;
    private List<OrderItem> items;

    public Order() {}

    public Order(String id, String userId, double amount, String currency, List<OrderItem> items) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.items = items;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}