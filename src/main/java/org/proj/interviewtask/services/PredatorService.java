package org.proj.interviewtask.services;

import org.proj.interviewtask.dtos.FeedingRequestDto;
import org.proj.interviewtask.models.Animal;
import org.proj.interviewtask.models.Predator;

public interface PredatorService<T extends Predator & Animal, R> extends AnimalService<T, R> {
    void feedPredator(String predatorName, FeedingRequestDto feedingRequest);
    boolean canEat(T predator, Animal prey);
}
