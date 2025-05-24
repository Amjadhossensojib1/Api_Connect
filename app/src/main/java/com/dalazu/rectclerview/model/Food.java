package com.dalazu.rectclerview.model;

public class Food {
    private String foodImage;
    private String foodName;

    public Food(String foodImage, String foodName) {
        this.foodImage = foodImage;
        this.foodName = foodName;
    }

    public String getFoodImage() {
        return foodImage;
    }

    public void setFoodImage(String foodImage) {
        this.foodImage = foodImage;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }
}
