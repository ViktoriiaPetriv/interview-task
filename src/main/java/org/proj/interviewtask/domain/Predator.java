package org.proj.interviewtask.domain;

import jakarta.persistence.Entity;

@Entity
public class Predator extends Animal{
    public Predator(String name) {
        super(name);
    }

    public Predator() {
        super();
    }

    @Override
    public boolean canEat(Edible food) {
        return food.getFoodType() == FoodType.ANIMAL_BASED;
    }
}
