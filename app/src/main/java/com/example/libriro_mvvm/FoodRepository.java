package com.example.libriro_mvvm;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class FoodRepository {
    
    private FoodLocalDataSource localDataSource;
    private MutableLiveData<List<FoodItems>> foodItemsLiveData = new MutableLiveData<>();

    public FoodRepository(Application application) {
        localDataSource = new FoodLocalDataSource(application);
    }

    // Get all food items from local data source
    public LiveData<List<FoodItems>> getAllFoodItems() {
        List<FoodItems> items = localDataSource.getAllFoodItems();
        foodItemsLiveData.setValue(items);
        return foodItemsLiveData;
    }

    // Insert food item
    public void insertFoodItem(FoodItems foodItem) {
        localDataSource.insertFoodItem(foodItem);
    }

    // Update food item
    public void updateFoodItem(FoodItems foodItem) {
        localDataSource.updateFoodItem(foodItem);
    }

    // Delete food item
    public void deleteFoodItem(FoodItems foodItem) {
        localDataSource.deleteFoodItem(foodItem);
    }

    // Search food items
    public LiveData<List<FoodItems>> searchFoodItems(String query) {
        List<FoodItems> items = localDataSource.searchFoodItems(query);
        foodItemsLiveData.setValue(items);
        return foodItemsLiveData;
    }
}
