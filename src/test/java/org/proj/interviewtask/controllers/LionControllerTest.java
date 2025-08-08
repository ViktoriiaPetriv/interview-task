package org.proj.interviewtask.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.proj.interviewtask.dtos.FeedingRequestDto;
import org.proj.interviewtask.dtos.LionDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.models.Cow;
import org.proj.interviewtask.models.Goat;
import org.proj.interviewtask.services.LionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = LionController.class)
@ActiveProfiles("test")
public class LionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LionService lionService;

    @Autowired
    private ObjectMapper objectMapper;

    private LionDto buildLionDto(String name) {
        LionDto lionDto = new LionDto();
        lionDto.setName(name);
        lionDto.setAlive(true);
        lionDto.setCreatedAt(LocalDateTime.now());
        lionDto.setUpdatedAt(LocalDateTime.now());
        lionDto.setEatenCows(List.of());
        lionDto.setEatenGoats(List.of());
        return lionDto;
    }

    @Test
    void createLion_shouldReturnCreatedLion() throws Exception {
        String name = "Simba";
        LionDto lionDto = buildLionDto(name);

        when(lionService.create(name)).thenReturn(lionDto);

        mockMvc.perform(post("/lions/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true))
                .andExpect(jsonPath("$.eatenCows").isArray())
                .andExpect(jsonPath("$.eatenGoats").isArray());
    }

    @Test
    void createLion_shouldReturnConflictRequest() throws Exception {
        String name = "Simba";

        when(lionService.create(name)).thenThrow(new EntityAlreadyExistsException("Lion with name " + name + " already exists"));
        mockMvc.perform(post("/lions/{name}", name))
                .andExpect(status().isConflict());
    }

    @Test
    void getAllLions_shouldReturnListOfLions() throws Exception {
        LionDto lion1 = new LionDto();
        lion1.setName("Simba");
        lion1.setAlive(true);
        lion1.setEatenCows(List.of(new Cow()));
        lion1.setEatenGoats(List.of());

        LionDto lion2 = new LionDto();
        lion2.setName("Nala");
        lion2.setAlive(false);
        lion2.setEatenCows(List.of());
        lion2.setEatenGoats(List.of(new Goat()));

        when(lionService.findAll()).thenReturn(List.of(lion1, lion2));

        mockMvc.perform(get("/lions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Simba"))
                .andExpect(jsonPath("$[1].name").value("Nala"));
    }

    @Test
    void getLionByName_shouldReturnLion() throws Exception {
        String name = "Simba";
        LionDto lionDto = buildLionDto(name);

        when(lionService.findByName(name)).thenReturn(Optional.of(lionDto));

        mockMvc.perform(get("/lions/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true));
    }

    @Test
    void getLionByName_shouldReturnNotFound() throws Exception {
        String name = "UnknownLion";

        when(lionService.findByName(name)).thenReturn(Optional.empty());

        mockMvc.perform(get("/lions/{name}", name))
                .andExpect(status().isNotFound());
    }

    @Test
    void feedLion_shouldSucceed() throws Exception {
        FeedingRequestDto request = new FeedingRequestDto();
        request.setFoodName("Betsy");
        request.setFoodType("cow");

        mockMvc.perform(put("/lions/{lionName}", "Simba")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void feedLion_invalidPrey_shouldReturnBadRequest() throws Exception {
        FeedingRequestDto request = new FeedingRequestDto();
        request.setFoodName("Betsy");
        request.setFoodType("invalid-prey");

        doThrow(new IncompatiblePreyException("Invalid prey type: invalid-prey"))
                .when(lionService).feedPredator(eq("Simba"), any(FeedingRequestDto.class));

        mockMvc.perform(put("/lions/{lionName}", "Simba")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void feedLion_shouldReturnBadRequestWhenLionCannotEat() throws Exception {
        FeedingRequestDto request = new FeedingRequestDto();
        request.setFoodName("Billy");
        request.setFoodType("goat");

        doThrow(new IncompatiblePreyException("Lion cannot eat this prey"))
                .when(lionService).feedPredator(eq("Simba"), any(FeedingRequestDto.class));

        mockMvc.perform(put("/lions/{lionName}", "Simba")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void feedLion_shouldReturnBadRequestOnValidationFailure() throws Exception {
        FeedingRequestDto request = new FeedingRequestDto(); // missing name and type

        mockMvc.perform(put("/lions/{lionName}", "Simba")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
