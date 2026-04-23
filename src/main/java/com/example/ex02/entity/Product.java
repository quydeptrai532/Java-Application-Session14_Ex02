package com.example.ex02.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {
    @Id
    private Long id;

    // Số lượng tồn kho
    private int stock;

    // Getter và Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}