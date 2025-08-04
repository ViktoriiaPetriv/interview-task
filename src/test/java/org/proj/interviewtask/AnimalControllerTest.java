package org.proj.interviewtask;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.proj.interviewtask.controller.AnimalController;
import org.proj.interviewtask.domain.AnimalType;
import org.proj.interviewtask.dto.AnimalDto;
import org.proj.interviewtask.dto.ResponseDto;
import org.proj.interviewtask.exception.DuplicateValueException;
import org.proj.interviewtask.exception.NotFoundException;
import org.proj.interviewtask.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnimalController.class)
class AnimalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AnimalService animalService;

    @Autowired
    private ObjectMapper objectMapper;

    private AnimalDto lionDto;
    private AnimalDto goatDto;
    private AnimalDto cowDto;

    @BeforeEach
    void setUp() {
        lionDto = new AnimalDto();
        lionDto.setName("Simba");
        lionDto.setAnimalType(AnimalType.LION);

        goatDto = new AnimalDto();
        goatDto.setName("Billy");
        goatDto.setAnimalType(AnimalType.GOAT);

        cowDto = new AnimalDto();
        cowDto.setName("Bessie");
        cowDto.setAnimalType(AnimalType.COW);
    }



    @Test
    void getAllAnimals_WhenEmpty_ShouldReturnEmptyList() throws Exception {
        when(animalService.findAll()).thenReturn(Arrays.asList());

        mockMvc.perform(get("/all"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(0));
    }


    @Test
    void addLion_WithValidName_ShouldCreateLion() throws Exception {
        when(animalService.create("Simba", AnimalType.LION)).thenReturn(lionDto);

        mockMvc.perform(post("/lions/Simba"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Simba"))
                .andExpect(jsonPath("$.animalType").value("LION"));
    }

    @Test
    void addLion_WhenAlreadyExists_ShouldReturnConflict() throws Exception {
        when(animalService.create("Simba", AnimalType.LION))
                .thenThrow(new DuplicateValueException("Animal already exists!"));

        mockMvc.perform(post("/lions/Simba"))
                .andExpect(status().isConflict())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("CONFLICT"))
                .andExpect(jsonPath("$.message").value("Animal already exists!"));
    }

    @Test
    void getLionsByName_WithExistingName_ShouldReturnLion() throws Exception {
        // Arrange
        when(animalService.findByNameAndType("Simba", AnimalType.LION)).thenReturn(lionDto);

        // Act & Assert
        mockMvc.perform(get("/lions/Simba"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Simba"))
                .andExpect(jsonPath("$.animalType").value("LION"));
    }

    @Test
    void getLionsByName_WithNonExistingName_ShouldReturnNotFound() throws Exception {
        when(animalService.findByNameAndType("NonExistent", AnimalType.LION))
                .thenThrow(new NotFoundException("Animal does not exists!"));

        mockMvc.perform(get("/lions/NonExistent"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value("Animal does not exists!"));
    }


    @Test
    void feedLion_WithValidPrey_ShouldReturnSuccessResponseDto() throws Exception {
        ResponseDto response = new ResponseDto(null, 200, "Simba successfully ate Billy");

        when(animalService.feedAnimal(eq("Simba"), eq(AnimalType.LION), any(AnimalDto.class)))
                .thenReturn(response);

        mockMvc.perform(put("/lions/Simba")
                        .param("foodName", "Billy")
                        .param("foodType", "GOAT"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("Simba successfully ate Billy"))
                .andExpect(jsonPath("$.error").doesNotExist());
    }


    @Test
    void feedLion_WhenCannotEat_ShouldReturnError() throws Exception {
        ResponseDto response = new ResponseDto("Invalid Action", 400, "Simba cannot eat Bessie");

        when(animalService.feedAnimal(eq("Simba"), eq(AnimalType.LION), any(AnimalDto.class)))
                .thenReturn(response);

        mockMvc.perform(put("/lions/Simba")
                        .param("foodName", "Bessie")
                        .param("foodType", "COW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Invalid Action"))
                .andExpect(jsonPath("$.message").value("Simba cannot eat Bessie"));
    }


    @Test
    void getListOfGoats_ShouldReturnListOfGoats() throws Exception {
        List<AnimalDto> goats = Arrays.asList(goatDto);
        when(animalService.findByAnimalType(AnimalType.GOAT)).thenReturn(goats);

        mockMvc.perform(get("/goats"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Billy"))
                .andExpect(jsonPath("$[0].animalType").value("GOAT"));
    }

    @Test
    void addGoat_WithValidName_ShouldCreateGoat() throws Exception {
        when(animalService.create("Billy", AnimalType.GOAT)).thenReturn(goatDto);

        mockMvc.perform(post("/goats/Billy"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Billy"))
                .andExpect(jsonPath("$.animalType").value("GOAT"));
    }

    @Test
    void getGoatsByName_WithExistingName_ShouldReturnGoat() throws Exception {
        when(animalService.findByNameAndType("Billy", AnimalType.GOAT)).thenReturn(goatDto);

        mockMvc.perform(get("/goats/Billy"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Billy"))
                .andExpect(jsonPath("$.animalType").value("GOAT"));
    }

    @Test
    void feedGoat_ShouldReturnSuccessResponseDto() throws Exception {
        ResponseDto response = new ResponseDto(null, 200, "Billy successfully ate grass");

        when(animalService.feedAnimal("Billy", AnimalType.GOAT)).thenReturn(response);

        mockMvc.perform(put("/goats/Billy"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("Billy successfully ate grass"))
                .andExpect(jsonPath("$.error").doesNotExist());
    }


    @Test
    void getListOfCows_ShouldReturnListOfCows() throws Exception {
        List<AnimalDto> cows = Arrays.asList(cowDto);
        when(animalService.findByAnimalType(AnimalType.COW)).thenReturn(cows);

        mockMvc.perform(get("/cows"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Bessie"))
                .andExpect(jsonPath("$[0].animalType").value("COW"));
    }

    @Test
    void addCow_WithValidName_ShouldCreateCow() throws Exception {
        when(animalService.create("Bessie", AnimalType.COW)).thenReturn(cowDto);

        mockMvc.perform(post("/cows/Bessie"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Bessie"))
                .andExpect(jsonPath("$.animalType").value("COW"));
    }

    @Test
    void getCowsByName_WithExistingName_ShouldReturnCow() throws Exception {
        when(animalService.findByNameAndType("Bessie", AnimalType.COW)).thenReturn(cowDto);

        mockMvc.perform(get("/cows/Bessie"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Bessie"))
                .andExpect(jsonPath("$.animalType").value("COW"));
    }

    @Test
    void feedCow_ShouldReturnSuccessResponseDto() throws Exception {
        ResponseDto response = new ResponseDto(null, 200, "Bessie successfully ate grass");

        when(animalService.feedAnimal("Bessie", AnimalType.COW)).thenReturn(response);

        mockMvc.perform(put("/cows/Bessie"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.message").value("Bessie successfully ate grass"))
                .andExpect(jsonPath("$.error").doesNotExist());
    }


}
