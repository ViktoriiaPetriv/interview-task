package org.proj.interviewtask.services;

import org.proj.interviewtask.models.Animal;
import org.proj.interviewtask.models.Food;
import org.proj.interviewtask.models.Herbivore;

public interface HerbivoreService<T extends Herbivore & Animal, R> extends AnimalService<T, R> {
    void feedHerbivore(String herbivoreName);
    boolean canEat(T herbivore, Food food);
}
