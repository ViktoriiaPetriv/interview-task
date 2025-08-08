package org.proj.interviewtask.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.proj.interviewtask.dtos.CowDto;
import org.proj.interviewtask.exceptions.EntityAlreadyExistsException;
import org.proj.interviewtask.exceptions.IncompatiblePreyException;
import org.proj.interviewtask.exceptions.NotFoundException;
import org.proj.interviewtask.services.CowService;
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

@WebMvcTest(controllers = CowController.class)
@ActiveProfiles("test")
public class CowControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CowService cowService;

    @Autowired
    private ObjectMapper objectMapper;

    private CowDto buildCowDto(String name) {
        CowDto cowDto = new CowDto();
        cowDto.setId(1L);
        cowDto.setName(name);
        cowDto.setAlive(true);
        cowDto.setCreatedAt(LocalDateTime.now());
        cowDto.setUpdatedAt(LocalDateTime.now());
        cowDto.setEatenByLionId(null);
        cowDto.setEatenGrassIds(List.of());
        return cowDto;
    }

    @Test
    void createCow_shouldReturnCreatedCow() throws Exception {
        String name = "Betsy";
        CowDto cowDto = buildCowDto(name);

        when(cowService.create(name)).thenReturn(cowDto);

        mockMvc.perform(post("/cows/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true))
                .andExpect(jsonPath("$.eatenByLionId").isEmpty())
                .andExpect(jsonPath("$.eatenGrassIds").isArray());
    }

    @Test
    void createCow_shouldReturnConflictWhenCowAlreadyExists() throws Exception {
        String name = "Betsy";

        when(cowService.create(name)).thenThrow(new EntityAlreadyExistsException("Cow with name '" + name + "' already exists"));

        mockMvc.perform(post("/cows/{name}", name))
                .andExpect(status().isConflict());
    }

    @Test
    void getAllCows_shouldReturnListOfCows() throws Exception {
        CowDto cow1 = buildCowDto("Betsy");
        cow1.setEatenGrassIds(List.of(1L, 2L));

        CowDto cow2 = buildCowDto("Daisy");
        cow2.setId(2L);
        cow2.setAlive(false);
        cow2.setEatenByLionId(1L);

        when(cowService.findAll()).thenReturn(List.of(cow1, cow2));

        mockMvc.perform(get("/cows"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Betsy"))
                .andExpect(jsonPath("$[0].alive").value(true))
                .andExpect(jsonPath("$[1].name").value("Daisy"))
                .andExpect(jsonPath("$[1].alive").value(false));
    }

    @Test
    void getCowByName_shouldReturnCow() throws Exception {
        String name = "Betsy";
        CowDto cowDto = buildCowDto(name);

        when(cowService.findByName(name)).thenReturn(Optional.of(cowDto));

        mockMvc.perform(get("/cows/{name}", name))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.alive").value(true));
    }

    @Test
    void getCowByName_shouldReturnNotFound() throws Exception {
        String name = "UnknownCow";

        when(cowService.findByName(name)).thenReturn(Optional.empty());

        mockMvc.perform(get("/cows/{name}", name))
                .andExpect(status().isNotFound());
    }

    @Test
    void feedCow_shouldSucceed() throws Exception {
        String name = "Betsy";

        mockMvc.perform(put("/cows/{name}", name))
                .andExpect(status().isOk());
    }

    @Test
    void feedCow_shouldReturnNotFoundWhenCowDoesNotExist() throws Exception {
        String name = "UnknownCow";

        doThrow(new NotFoundException("Cow not found: " + name))
                .when(cowService).feedHerbivore(eq(name));

        mockMvc.perform(put("/cows/{name}", name))
                .andExpect(status().isNotFound());
    }

    @Test
    void feedCow_shouldReturnBadRequestWhenCowCannotEat() throws Exception {
        String name = "DeadCow";

        doThrow(new IncompatiblePreyException("Dead cow cannot eat"))
                .when(cowService).feedHerbivore(eq(name));

        mockMvc.perform(put("/cows/{name}", name))
                .andExpect(status().isBadRequest());
    }
}
