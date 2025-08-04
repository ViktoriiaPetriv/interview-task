package org.proj.interviewtask.service;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dto.ResponseDto;
import org.proj.interviewtask.exception.DuplicateValueException;
import org.proj.interviewtask.exception.NotFoundException;
import org.proj.interviewtask.domain.*;
import org.proj.interviewtask.dto.AnimalDto;
import org.proj.interviewtask.mapper.AnimalMapper;
import org.proj.interviewtask.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final AnimalMapper animalMapper;

    public AnimalDto create(String name, AnimalType animalType) {
        boolean exists = animalRepository.existsByName(name);

        if (exists) {
            throw new DuplicateValueException("Animal already exists!");
        }

        Animal animal = switch (animalType){
            case LION -> new Predator(name);
            case COW, GOAT -> new Herbivore(name);
        };

        animal.setAnimalType(animalType);
        animal = animalRepository.save(animal);
        return animalMapper.toDto(animal);
    }


    public List<AnimalDto> findAll() {
        List<Animal> animals = animalRepository.findAll();
        return animalMapper.toDtoList(animals);
    }

    public List<AnimalDto> findByAnimalType(AnimalType animalType) {
        List<Animal> animals = animalRepository.findAllByAnimalType(animalType);
        return animalMapper.toDtoList(animals);
    }


    public AnimalDto findByNameAndType(String name, AnimalType animalType) {
        boolean existsByName = animalRepository.existsByName(name);

        if (!existsByName) {
            throw new NotFoundException("Animal does not exists!");
        }

        return animalMapper.toDto(animalRepository.findByNameAndAnimalType(name, animalType));
    }


    private ResponseDto feedPredator(String predatorName, AnimalType predatorType, AnimalDto animalDto) {
        Animal predator = animalRepository.findByNameAndAnimalType(predatorName, predatorType);
        if (predator == null) {
            throw new NotFoundException("Predator %s not found!".formatted(predatorName));
        }

        Animal prey = animalRepository.findByNameAndAnimalType(animalDto.getName(), animalDto.getAnimalType());
        if (prey == null) {
            throw new NotFoundException("Prey %s not found!".formatted(animalDto.getName()));
        }

        if (predator.canEat(prey)) {
            animalRepository.delete(prey);
            return new ResponseDto(null, 200,  "%s successfully ate %s".formatted(predatorName, animalDto.getName()));
        } else {
            return new ResponseDto("Invalid Action", 400, "%s cannot eat %s".formatted(predatorName, animalDto.getName()));
        }
    }


    private ResponseDto feedHerbivore(String herbivoreName, AnimalType herbivoreType) {
        Animal herbivore = animalRepository.findByNameAndAnimalType(herbivoreName, herbivoreType);
        if (herbivore == null) {
            throw new IllegalArgumentException("Herbivore %s not found!".formatted(herbivoreName));
        }

        PlantBasedFood grass = new PlantBasedFood("grass");

        if (herbivore.canEat(grass)) {
            return new ResponseDto(null, 200, "%s successfully ate %s".formatted(herbivoreName, grass.getName()));
        } else {
            return new ResponseDto("Invalid Action", 400, "%s cannot eat %s".formatted(herbivoreName, grass.getName()));
        }
    }

    public ResponseDto feedAnimal(String animalName, AnimalType animalType, AnimalDto animalDto) {
        return switch (animalType) {
            case LION -> feedPredator(animalName, animalType, animalDto);
            case COW, GOAT -> feedHerbivore(animalName, animalType);
        };
    }


    public ResponseDto feedAnimal(String animalName, AnimalType animalType) {
        if (animalType == AnimalType.LION) {
            return new ResponseDto("Missing Input", 400, "Lions require prey to feed on!");
        }
        return feedHerbivore(animalName, animalType);
    }
}
