package org.proj.interviewtask.domain;


public abstract class Food implements Edible {
    private final String name;

    public Food(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public abstract FoodType getFoodType();
}
