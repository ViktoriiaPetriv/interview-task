package org.proj.interviewtask.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.proj.interviewtask.dtos.GoatDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.exceptions.NotFoundException;
import org.proj.interviewtask.services.GoatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = GoatController.class)
@ActiveProfiles("test")
public class GoatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GoatService goatService;

    @Autowired
    private ObjectMapper objectMapper;

    private GoatDto buildGoatDto(String name) {
        GoatDto goatDto = new GoatDto();
        goatDto.setId(1L);
        goatDto.setName(name);
        goatDto.setAlive(true);
        goatDto.setCreatedAt(LocalDateTime.now());
        goatDto.setUpdatedAt(LocalDateTime.now());
        goatDto.setEatenByLionId(null);
        goatDto.setEatenGrassIds(List.of());
        return goatDto;
    }

    @Test
    void createGoat_shouldReturnCreatedGoat() throws Exception {
        String name = "Bibi";
        GoatDto goatDto = buildGoatDto(name);

        when(goatService.create(name)).thenReturn(goatDto);

        mockMvc.perform(post("/goats/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true))
                .andExpect(jsonPath("$.eatenByLionId").isEmpty())
                .andExpect(jsonPath("$.eatenGrassIds").isArray());
    }

    @Test
    void createGoat_shouldReturnBadRequestGoat() throws Exception {
        String name = "Bibi";

        when(goatService.create(name)).thenThrow(new EntityAlreadyExistsException("Goat with name " + name + " already exists"));

        mockMvc.perform(post("/goats/{name}", name))
                .andExpect(status().isConflict());
    }

    @Test
    void getAllGoats_shouldReturnListOfGoats() throws Exception {
        GoatDto goatDto1 = buildGoatDto("Bibi");
        goatDto1.setEatenGrassIds(List.of(1L, 2L));

        GoatDto goatDto2 = buildGoatDto("Elly");
        goatDto2.setId(2L);
        goatDto2.setAlive(false);
        goatDto2.setEatenByLionId(1L);

        when(goatService.findAll()).thenReturn(List.of(goatDto1, goatDto2));

        mockMvc.perform(get("/goats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Bibi"))
                .andExpect(jsonPath("$[0].alive").value(true))
                .andExpect(jsonPath("$[1].name").value("Elly"))
                .andExpect(jsonPath("$[1].alive").value(false));
    }

    @Test
    void getGoatByName_shouldReturnGoat() throws Exception {
        String name = "Bibi";
        GoatDto goatDto = buildGoatDto(name);

        when(goatService.findByName(name)).thenReturn(Optional.of(goatDto));

        mockMvc.perform(get("/goats/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true));
    }

    @Test
    void getGoatByName_shouldReturnNotFoundGoat() throws Exception {
        String name = "UnknownGoat";

        when(goatService.findByName(name)).thenReturn(Optional.empty());

        mockMvc.perform(get("/goats/{name}", name))
                .andExpect(status().isNotFound());
    }

    @Test
    void feedGoat_shouldSucceed() throws Exception {
        String name = "Bibi";

        mockMvc.perform(put("/goats/{name}", name))
                .andExpect(status().isOk());
    }

    @Test
    void feedGoat_shouldReturnNotFoundWhenGoatDoesNotExist() throws Exception {
        String name = "UnknownGoat";

        doThrow(new NotFoundException("Goat not found: " + name))
                .when(goatService).feedHerbivore(eq(name));
    }

    @Test
    void feedGoat_shouldReturnBadRequestWhenGoatDoesNotExist() throws Exception {
        String name = "Bibi";

        doThrow(new IncompatiblePreyException("Dead goat cannot eat"))
                .when(goatService).feedHerbivore(eq(name));

        mockMvc.perform(put("/goats/{name}", name))
                .andExpect(status().isBadRequest());
    }
}
