package org.proj.interviewtask.domain;

public class PlantBasedFood extends Food{
    public PlantBasedFood(String foodName) {
        super(foodName);
    }

    @Override
    public FoodType getFoodType() {
        return FoodType.PLANT_BASED;
    }
}
