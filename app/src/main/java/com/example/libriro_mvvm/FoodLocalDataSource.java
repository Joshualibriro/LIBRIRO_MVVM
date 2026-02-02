package com.example.libriro_mvvm;

import android.app.Application;
import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class FoodLocalDataSource {
    
    private Context context;
    private static List<FoodItems> foodItems;

    public FoodLocalDataSource(Application application) {
        this.context = application.getApplicationContext();
        initializeFoodData();
    }

    private void initializeFoodData() {
        if (foodItems == null) {
            foodItems = new ArrayList<>();
            // Using system drawables as placeholders if custom ones are missing
            int placeholder = android.R.drawable.ic_menu_gallery;
            
            foodItems.add(new FoodItems(1, placeholder, "Delicious Burger", "P100", 
                    "A juicy beef burger with fresh lettuce and tomato", 4.5));
            foodItems.add(new FoodItems(2, placeholder, "Cheesy Pizza", "P100", 
                    "Classic pizza with mozzarella cheese and fresh basil", 4.7));
            foodItems.add(new FoodItems(3, placeholder, "Golden Fries", "P50", 
                    "Crispy golden fries with sea salt", 4.3));
        }
    }

    public List<FoodItems> getAllFoodItems() {
        return new ArrayList<>(foodItems);
    }

    public FoodItems getFoodItemById(int id) {
        for (FoodItems item : foodItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public void insertFoodItem(FoodItems foodItem) {
        if (foodItems != null) {
            foodItems.add(foodItem);
        }
    }

    public void updateFoodItem(FoodItems foodItem) {
        if (foodItems != null) {
            for (int i = 0; i < foodItems.size(); i++) {
                if (foodItems.get(i).getId() == foodItem.getId()) {
                    foodItems.set(i, foodItem);
                    break;
                }
            }
        }
    }

    public void deleteFoodItem(FoodItems foodItem) {
        if (foodItems != null) {
            foodItems.remove(foodItem);
        }
    }

    public List<FoodItems> searchFoodItems(String query) {
        List<FoodItems> results = new ArrayList<>();
        if (foodItems != null) {
            for (FoodItems item : foodItems) {
                if (item.getName().toLowerCase().contains(query.toLowerCase()) ||
                    item.getDescription().toLowerCase().contains(query.toLowerCase())) {
                    results.add(item);
                }
            }
        }
        return results;
    }
}
