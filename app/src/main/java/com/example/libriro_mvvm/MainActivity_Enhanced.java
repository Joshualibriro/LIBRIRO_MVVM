package com.example.libriro_mvvm;

import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity_Enhanced extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FoodAdapter foodAdapter;
    private FoodViewModel foodViewModel;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Apply window insets for edge-to-edge display
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return WindowInsetsCompat.CONSUMED;
            });
        }

        // Initialize views
        recyclerView = findViewById(R.id.recyclerview);
        searchView = findViewById(R.id.search_view);

        // Set up RecyclerView
        setupRecyclerView();

        // Initialize ViewModel
        foodViewModel = new ViewModelProvider(this).get(FoodViewModel.class);

        // Observe LiveData from ViewModel
        observeViewModel();

        // Set up search functionality
        setupSearchView();
    }

    private void setupRecyclerView() {
        // Use GridLayoutManager for a better visual layout (2 columns)
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        foodAdapter = new FoodAdapter(this, null);
        recyclerView.setAdapter(foodAdapter);

        // Set up item click listener
        foodAdapter.setOnItemClickListener(foodItem -> {
            Toast.makeText(MainActivity_Enhanced.this, 
                    "Selected: " + foodItem.getName() + " - " + foodItem.getPrice(), 
                    Toast.LENGTH_SHORT).show();
            foodViewModel.setSelectedFoodItem(foodItem);
        });
    }

    private void observeViewModel() {
        // Observe all food items from ViewModel
        foodViewModel.getAllFoodItems().observe(this, foodItems -> {
            if (foodItems != null) {
                foodAdapter.updateData(foodItems);
            }
        });

        // Observe selected food item
        foodViewModel.getSelectedFoodItem().observe(this, selectedItem -> {
            if (selectedItem != null) {
                // Log or handle selection if needed
                System.out.println("Selected item: " + selectedItem.getName());
            }
        });
    }

    private void setupSearchView() {
        if (searchView != null) {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    foodViewModel.searchFood(query);
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    foodViewModel.searchFood(newText);
                    return true;
                }
            });
        }
    }
}
