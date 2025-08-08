package org.proj.interviewtask.controllers;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.GoatDto;
import org.proj.interviewtask.models.Goat;
import org.proj.interviewtask.services.HerbivoreService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/goats")
@RequiredArgsConstructor
public class GoatController {

    private final HerbivoreService<Goat, GoatDto> goatService;

    @PostMapping("/{name}")
    public GoatDto createGoat(@PathVariable String name) {
        return goatService.create(name);
    }

    @GetMapping
    public List<GoatDto> getAllGoats() {
        return goatService.findAll();
    }

    @GetMapping("/{name}")
    public GoatDto getGoatByName(@PathVariable String name) {
        return goatService.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{name}")
    public void feedGoat(@PathVariable String name) {
        goatService.feedHerbivore(name);
    }
}