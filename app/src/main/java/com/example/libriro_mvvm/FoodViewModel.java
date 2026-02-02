package com.example.libriro_mvvm;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class FoodViewModel extends AndroidViewModel {
    
    private FoodRepository foodRepository;
    private LiveData<List<FoodItems>> allFoodItems;
    private MutableLiveData<FoodItems> selectedFoodItem = new MutableLiveData<>();

    public FoodViewModel(Application application) {
        super(application);
        foodRepository = new FoodRepository(application);
        allFoodItems = foodRepository.getAllFoodItems();
    }

    // Get all food items
    public LiveData<List<FoodItems>> getAllFoodItems() {
        return allFoodItems;
    }

    // Search food items
    public void searchFood(String query) {
        foodRepository.searchFoodItems(query);
    }

    // Get selected food item
    public LiveData<FoodItems> getSelectedFoodItem() {
        return selectedFoodItem;
    }

    // Set selected food item
    public void setSelectedFoodItem(FoodItems foodItem) {
        selectedFoodItem.setValue(foodItem);
    }

    // Insert food item
    public void insertFoodItem(FoodItems foodItem) {
        foodRepository.insertFoodItem(foodItem);
    }

    // Update food item
    public void updateFoodItem(FoodItems foodItem) {
        foodRepository.updateFoodItem(foodItem);
    }

    // Delete food item
    public void deleteFoodItem(FoodItems foodItem) {
        foodRepository.deleteFoodItem(foodItem);
    }
}
