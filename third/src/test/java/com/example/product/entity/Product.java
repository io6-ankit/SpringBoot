
package com.example.product.entity;

import jakarta.persistence.Entity;

@Entity
public class Product {
    private Long id;
    private String name;
    private String description;
    private double price;

}
