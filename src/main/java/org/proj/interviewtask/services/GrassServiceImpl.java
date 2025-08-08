package org.proj.interviewtask.services;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.models.Grass;
import org.proj.interviewtask.repositories.GrassRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class GrassServiceImpl implements FoodService<Grass> {
    private final GrassRepository grassRepository;

    @Override
    public Grass create() {
        return grassRepository.save(new Grass());
    }

    @Override
    public List<Grass> findAll() {
        return grassRepository.findAll();
    }

    @Override
    public List<Grass> findUnconsumed() {
        return grassRepository.findUnconsumedGrass();
    }

    @Override
    public void delete(Long id) {
        grassRepository.deleteById(id);
    }
}
