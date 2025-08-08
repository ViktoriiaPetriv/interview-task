package org.proj.interviewtask.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.FeedingRequestDto;
import org.proj.interviewtask.dtos.LionDto;
import org.proj.interviewtask.services.LionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/lions")
@RequiredArgsConstructor
public class LionController {

    private final LionService lionService;

    @PostMapping("/{name}")
    public LionDto createLion(@PathVariable String name) {
        return lionService.create(name);
    }

    @GetMapping
    public List<LionDto> getAllLions() {
        return lionService.findAll();
    }

    @GetMapping("/{name}")
    public LionDto getLionByName(@PathVariable String name) {
        return lionService.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{lionName}")
    public void feedLion(@PathVariable String lionName, @Valid @RequestBody FeedingRequestDto feedingRequestDto) {
        lionService.feedPredator(lionName, feedingRequestDto);
    }
}
