package org.proj.interviewtask.services;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.CowDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.exceptions.NotFoundException;
import org.proj.interviewtask.mappers.CowMapper;
import org.proj.interviewtask.models.Cow;
import org.proj.interviewtask.models.Food;
import org.proj.interviewtask.models.Grass;
import org.proj.interviewtask.repositories.CowRepository;
import org.proj.interviewtask.repositories.GrassRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CowServiceImpl implements CowService {

    private final CowRepository cowRepository;
    private final GrassRepository grassRepository;
    private final CowMapper cowMapper;

    @Override
    public CowDto create(String name) {
        if (exists(name)) {
            throw new EntityAlreadyExistsException("Cow with name '" + name + "' already exists");
        }
        Cow savedCow = cowRepository.save(new Cow(name));
        return cowMapper.toDto(savedCow);
    }

    @Override
    public List<CowDto> findAll() {
        return cowMapper.toDtos(cowRepository.findAll());
    }

    @Override
    public Optional<CowDto> findByName(String name) {
        return cowRepository.findByName(name)
                .map(cowMapper::toDto);
    }

    @Override
    public Optional<CowDto> findById(Long id) {
        return cowRepository.findById(id)
                .map(cowMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        cowRepository.deleteById(id);
    }

    @Override
    public boolean exists(String name) {
        return cowRepository.existsByName(name);
    }

    @Override
    public void feedHerbivore(String cowName) {
        Cow cow = cowRepository.findByName(cowName)
                .orElseThrow(() -> new NotFoundException("Cow not found: " + cowName));

        if (!cow.canEat()) {
            throw new IncompatiblePreyException("Dead cow cannot eat");
        }

        List<Grass> availableGrass = grassRepository.findUnconsumedGrass();
        Grass grass;

        if (availableGrass.isEmpty()) {
            grass = grassRepository.save(new Grass());
        } else {
            grass = availableGrass.get(0);
        }

        cow.eat(grass);
        cowRepository.save(cow);
        grassRepository.save(grass);
    }

    @Override
    public boolean canEat(Cow cow, Food food) {
        return cow.canEat(food);
    }
}
