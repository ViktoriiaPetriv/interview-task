package org.proj.interviewtask.domain;

import jakarta.persistence.Entity;

@Entity
public class Herbivore extends Animal {
    public Herbivore(String name) {
        super(name);
    }

    public Herbivore() {
        super();
    }

    @Override
    public boolean canEat(Edible food) {
        return food.getFoodType() == FoodType.PLANT_BASED;
    }
}
