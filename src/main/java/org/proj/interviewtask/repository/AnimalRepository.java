package org.proj.interviewtask.repository;

import org.proj.interviewtask.domain.Animal;
import org.proj.interviewtask.domain.AnimalType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    boolean existsByName(String name);

    List<Animal> findAllByAnimalType(AnimalType animalType);
    Animal findByNameAndAnimalType(String name, AnimalType animalType);
}
