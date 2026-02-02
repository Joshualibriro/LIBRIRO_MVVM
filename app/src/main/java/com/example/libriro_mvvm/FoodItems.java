package com.example.libriro_mvvm;

public class FoodItems {
    private int id;
    private int imageResId;
    private String name;
    private String price;
    private String description;
    private double rating;

    // Constructor with all fields
    public FoodItems(int id, int imageResId, String name, String price, String description, double rating) {
        this.id = id;
        this.imageResId = imageResId;
        this.name = name;
        this.price = price;
        this.description = description;
        this.rating = rating;
    }

    // Constructor with basic fields (for backward compatibility)
    public FoodItems(int imageResId, String name, String price) {
        this.imageResId = imageResId;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
