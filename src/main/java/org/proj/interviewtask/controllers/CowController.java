package org.proj.interviewtask.controllers;

import lombok.RequiredArgsConstructor;
import org.proj.interviewtask.dtos.CowDto;
import org.proj.interviewtask.models.Cow;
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
@RequestMapping("/cows")
@RequiredArgsConstructor
public class CowController {

    private final HerbivoreService<Cow, CowDto> cowService;

    @PostMapping("/{name}")
    public CowDto createCow(@PathVariable String name) {
        return cowService.create(name);
    }

    @GetMapping
    public List<CowDto> getAllCows() {
        return cowService.findAll();
    }

    @GetMapping("/{name}")
    public CowDto getCowByName(@PathVariable String name) {
        return cowService.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{name}")
    public void feedCow(@PathVariable String name) {
        cowService.feedHerbivore(name);
    }
}