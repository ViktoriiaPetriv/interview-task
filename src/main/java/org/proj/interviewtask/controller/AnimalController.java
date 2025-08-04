package org.proj.interviewtask.controller;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.domain.AnimalType;
import org.proj.interviewtask.dto.AnimalDto;
import org.proj.interviewtask.dto.ResponseDto;
import org.proj.interviewtask.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping
@RestController
public class AnimalController {
    private final AnimalService animalService;

    @GetMapping("/all")
    public List<AnimalDto> getAll(){
        return animalService.findAll();
    }

    @GetMapping("/lions")
    public List<AnimalDto> getListOfLions() {
        return animalService.findByAnimalType(AnimalType.LION);
    }

    @PostMapping("/lions/{name}")
    public AnimalDto addLion(@PathVariable String name) {
        return animalService.create(name, AnimalType.LION);
    }

    @GetMapping("/lions/{name}")
    public AnimalDto getLionsByName(@PathVariable String name) {
        return animalService.findByNameAndType(name, AnimalType.LION);
    }


    @PutMapping("/lions/{name}")
    public ResponseDto feedLion(@PathVariable String name,
                           @RequestParam String foodName,
                           @RequestParam AnimalType foodType) {
        AnimalDto animalDto = new AnimalDto();
        animalDto.setName(foodName);
        animalDto.setAnimalType(foodType);

        return animalService.feedAnimal(name, AnimalType.LION, animalDto);
    }


    @GetMapping("/goats")
    public List<AnimalDto> getListOfGoats() {
        return animalService.findByAnimalType(AnimalType.GOAT);
    }

    @PostMapping("/goats/{name}")
    public AnimalDto addGoat(@PathVariable String name) {
        return animalService.create(name, AnimalType.GOAT);
    }

    @GetMapping("/goats/{name}")
    public AnimalDto getGoatsByName(@PathVariable String name) {
        return animalService.findByNameAndType(name, AnimalType.GOAT);
    }

    @PutMapping("/goats/{name}")
    public ResponseDto feedGoat(@PathVariable String name) {
        return animalService.feedAnimal(name, AnimalType.GOAT);
    }


    @GetMapping("/cows")
    public List<AnimalDto> getListOfCows() {
        return animalService.findByAnimalType(AnimalType.COW);
    }

    @PostMapping("/cows/{name}")
    public AnimalDto addCow(@PathVariable String name) {
        return animalService.create(name, AnimalType.COW);
    }

    @GetMapping("/cows/{name}")
    public AnimalDto getCowsByName(@PathVariable String name) {
        return animalService.findByNameAndType(name, AnimalType.COW);
    }

    @PutMapping("/cows/{name}")
    public ResponseDto feedCow(@PathVariable String name) {
        return animalService.feedAnimal(name, AnimalType.COW);
    }
}
