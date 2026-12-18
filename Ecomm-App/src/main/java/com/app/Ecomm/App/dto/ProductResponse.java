package com.app.Ecomm.App.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private Double price ;
    private String category;
    private String imageUrl;
    private  boolean active ;
    private Integer stockQuantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;



}
