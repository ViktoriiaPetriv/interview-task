package org.proj.interviewtask.services;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.FeedingRequestDto;
import org.proj.interviewtask.dtos.LionDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.exceptions.NotFoundException;
import org.proj.interviewtask.mappers.LionMapper;
import org.proj.interviewtask.models.Animal;
import org.proj.interviewtask.models.Cow;
import org.proj.interviewtask.models.Goat;
import org.proj.interviewtask.models.Lion;
import org.proj.interviewtask.repositories.CowRepository;
import org.proj.interviewtask.repositories.GoatRepository;
import org.proj.interviewtask.repositories.LionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class LionServiceImpl implements LionService {
    private final LionRepository lionRepository;
    private final GoatRepository goatRepository;
    private final CowRepository cowRepository;
    private final LionMapper lionMapper;

    @Override
    public void feedPredator(String predatorName, FeedingRequestDto feedingRequestDto) {
        Lion lion = lionRepository.findByName(predatorName)
                .orElseThrow(() -> new NotFoundException("Lion not found"));

        Animal prey = findPrey(feedingRequestDto.getFoodName(), feedingRequestDto.getFoodType());

        if (!canEat(lion, prey)) {
            throw new IncompatiblePreyException("Lion cannot eat this prey");
        }

        lion.eat(prey);
        lionRepository.save(lion);

        if (prey instanceof Cow) {
            cowRepository.save((Cow) prey);
        } else if (prey instanceof Goat) {
            goatRepository.save((Goat) prey);
        }
    }

    @Override
    public boolean canEat(Lion lion, Animal prey) {
        return lion.canEat(prey);
    }

    @Override
    public LionDto create(String name) {
        if (exists(name)) {
            throw new EntityAlreadyExistsException("Lion with name " + name + " already exists");
        }
        return lionMapper.toDto(lionRepository.save(new Lion(name)));
    }

    @Override
    public List<LionDto> findAll() {
        return lionMapper.toDtos(lionRepository.findAll());
    }

    @Override
    public Optional<LionDto> findByName(String name) {
        return lionRepository.findByName(name)
                .map(lionMapper::toDto);
    }

    @Override
    public Optional<LionDto> findById(Long id) {
        return lionRepository.findById(id)
                .map(lionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        if (!lionRepository.existsById(id)) {
            throw new NotFoundException("Lion with id " + id + " does not exist");
        }
        lionRepository.deleteById(id);
    }

    @Override
    public boolean exists(String name) {
        return lionRepository.existsByName(name);
    }


    private Animal findPrey(String preyName, String preyType) {
        return switch (preyType.toLowerCase()) {
            case "cow" -> cowRepository.findByName(preyName)
                    .orElseThrow(() -> new NotFoundException("Cow not found: " + preyName));
            case "goat" -> goatRepository.findByName(preyName)
                    .orElseThrow(() -> new NotFoundException("Goat not found: " + preyName));
            default -> throw new IncompatiblePreyException("Invalid prey type: " + preyType);
        };
    }
}
