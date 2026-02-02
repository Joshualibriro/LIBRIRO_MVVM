# Android MVVM Project Structure Guide

## Project Architecture Overview

```
com.example.mvvm/
├── data/
│   ├── model/
│   │   └── FoodItems.java
│   ├── repository/
│   │   └── FoodRepository.java
│   └── local/
│       └── FoodLocalDataSource.java
├── ui/
│   ├── activities/
│   │   └── MainActivity.java
│   ├── adapters/
│   │   └── FoodAdapter.java
│   └── viewmodels/
│       └── FoodViewModel.java
└── resources/
    ├── layout/
    │   ├── activity_main.xml
    │   └── item_food.xml
    └── values/
        ├── strings.xml
        ├── colors.xml
        └── dimens.xml
```

## MVVM Components Explanation

### 1. **Model** (Data Layer)
- Data classes that represent your entities
- Plain objects that hold data (FoodItems, User, Product, etc.)

### 2. **Repository** (Data Access Layer)
- Abstracts data sources
- Combines data from multiple sources
- Provides clean API to ViewModel

### 3. **ViewModel** (Presentation Logic)
- Holds UI-related data
- Survives configuration changes
- Communicates between View and Model
- Uses LiveData for reactive updates

### 4. **View** (UI Layer)
- Activity/Fragment that displays data
- Observes ViewModel's LiveData
- Handles user interactions
- Passes actions to ViewModel

### 5. **Adapter** (RecyclerView)
- Binds data to UI elements
- Handles item click listeners
- Manages view recycling

## Dependencies to Add to build.gradle

```gradle
dependencies {
    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.1'
    
    // Lifecycle & ViewModel
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.6.1'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.6.1'
    implementation 'androidx.lifecycle:lifecycle-runtime:2.6.1'
    
    // Room Database (Optional - for local persistence)
    implementation 'androidx.room:room-runtime:2.5.1'
    annotationProcessor 'androidx.room:room-compiler:2.5.1'
    
    // Coroutines (for async operations)
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.1'
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1'
}
```

## Best Practices

1. **Separation of Concerns**: Each layer has a specific responsibility
2. **Testability**: ViewModel can be tested independently
3. **Lifecycle Awareness**: Survives configuration changes (rotation, etc.)
4. **Reactive UI**: LiveData automatically updates UI when data changes
5. **No direct database calls in Activity**: All data access goes through Repository
