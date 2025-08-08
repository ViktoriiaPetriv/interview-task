package org.proj.interviewtask.services;

import org.proj.interviewtask.models.Animal;

import java.util.List;
import java.util.Optional;

public interface AnimalService<T extends Animal, R> {
    R create(String name);
    List<R> findAll();
    Optional<R> findByName(String name);
    Optional<R> findById(Long id);
    void delete(Long id);
    boolean exists(String name);
}
