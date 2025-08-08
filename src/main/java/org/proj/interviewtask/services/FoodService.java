package org.proj.interviewtask.services;

import org.proj.interviewtask.models.Food;

import java.util.List;

public interface FoodService<T extends Food> {
    T create();
    List<T> findAll();
    List<T> findUnconsumed();
    void delete(Long id);
}
