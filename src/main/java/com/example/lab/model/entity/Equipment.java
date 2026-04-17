package com.example.lab.model.entity;

public class Equipment {
    private String id;
    private String name;
    private int stock;

    public Equipment(String id, String name, int stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }
}