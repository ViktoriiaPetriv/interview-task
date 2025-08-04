package org.proj.interviewtask.domain;

public class AnimalBasedFood extends Food {
    public AnimalBasedFood(String foodName) {
        super(foodName);
    }

    @Override
    public FoodType getFoodType() {
        return FoodType.ANIMAL_BASED;
    }

}
