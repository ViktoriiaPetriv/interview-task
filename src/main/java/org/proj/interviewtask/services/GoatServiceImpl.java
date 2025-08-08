package org.proj.interviewtask.services;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.GoatDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.exceptions.NotFoundException;
import org.proj.interviewtask.mappers.GoatMapper;
import org.proj.interviewtask.models.Food;
import org.proj.interviewtask.models.Goat;
import org.proj.interviewtask.models.Grass;
import org.proj.interviewtask.repositories.GoatRepository;
import org.proj.interviewtask.repositories.GrassRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class GoatServiceImpl implements GoatService {

    private final GoatRepository goatRepository;
    private final GrassRepository grassRepository;
    private final GoatMapper goatMapper;

    @Override
    public GoatDto create(String name) {
        if (exists(name)) {
            throw new EntityAlreadyExistsException("Goat with name '" + name + "' already exists");
        }
        Goat savedGoat = goatRepository.save(new Goat(name));
        return goatMapper.toDto(savedGoat);
    }

    @Override
    public List<GoatDto> findAll() {
        return goatMapper.toDtos(goatRepository.findAll());
    }

    @Override
    public Optional<GoatDto> findByName(String name) {
        return goatRepository.findByName(name)
                .map(goatMapper::toDto);
    }

    @Override
    public Optional<GoatDto> findById(Long id) {
        return goatRepository.findById(id)
                .map(goatMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        goatRepository.deleteById(id);
    }

    @Override
    public boolean exists(String name) {
        return goatRepository.existsByName(name);
    }

    @Override
    public void feedHerbivore(String goatName) {
        Goat goat = goatRepository.findByName(goatName)
                .orElseThrow(() -> new NotFoundException("Goat not found: " + goatName));

        if (!goat.canEat()) {
            throw new IncompatiblePreyException("Dead goat cannot eat");
        }

        List<Grass> availableGrass = grassRepository.findUnconsumedGrass();
        Grass grass;

        if (availableGrass.isEmpty()) {
            grass = grassRepository.save(new Grass());
        } else {
            grass = availableGrass.get(0);
        }

        goat.eat(grass);
        goatRepository.save(goat);
        grassRepository.save(grass);
    }

    @Override
    public boolean canEat(Goat goat, Food food) {
        return goat.canEat(food);
    }
}
