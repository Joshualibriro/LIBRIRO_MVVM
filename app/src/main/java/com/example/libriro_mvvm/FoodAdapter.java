package com.example.libriro_mvvm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    private final Context context;
    private List<FoodItems> foodItems;
    private OnItemClickListener onItemClickListener;

    public interface OnItemClickListener {
        void onItemClick(FoodItems foodItem);
    }

    public FoodAdapter(Context context, List<FoodItems> foodItems) {
        this.context = context;
        this.foodItems = foodItems;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_food, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        if (foodItems != null) {
            FoodItems item = foodItems.get(position);
            holder.bind(item);
        }
    }

    @Override
    public int getItemCount() {
        return foodItems != null ? foodItems.size() : 0;
    }

    public void updateData(List<FoodItems> newItems) {
        this.foodItems = newItems;
        notifyDataSetChanged();
    }

    public class FoodViewHolder extends RecyclerView.ViewHolder {

        private final ImageView foodImage;
        private final TextView foodName;
        private final TextView foodPrice;
        private final TextView foodDescription;
        private final RatingBar ratingBar;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            foodImage = itemView.findViewById(R.id.food_image);
            foodName = itemView.findViewById(R.id.food_name);
            foodPrice = itemView.findViewById(R.id.food_price);
            foodDescription = itemView.findViewById(R.id.food_description);
            ratingBar = itemView.findViewById(R.id.rating_bar);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemClickListener != null) {
                    onItemClickListener.onItemClick(foodItems.get(position));
                }
            });
        }

        public void bind(FoodItems foodItem) {
            foodImage.setImageResource(foodItem.getImageResId());
            foodName.setText(foodItem.getName());
            foodPrice.setText(foodItem.getPrice());
            foodDescription.setText(foodItem.getDescription());
            ratingBar.setRating((float) foodItem.getRating());
        }
    }
}
