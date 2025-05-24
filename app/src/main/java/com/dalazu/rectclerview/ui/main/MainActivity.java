package com.dalazu.rectclerview.ui.main;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.rectclerview.R;
import com.dalazu.rectclerview.model.Food;
import com.dalazu.rectclerview.utils.FoodAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Food> foodList;
    private FoodAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_View);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        foodList = new ArrayList<>();
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));
        foodList.add(new Food("https://static.vecteezy.com/system/resources/thumbnails/047/820/734/small/high-quality-mouth-watering-delicious-food-image-isolated-free-png.png","Beef Rezala"));

        adapter = new FoodAdapter(foodList);
        recyclerView.setAdapter(adapter);


    }
}