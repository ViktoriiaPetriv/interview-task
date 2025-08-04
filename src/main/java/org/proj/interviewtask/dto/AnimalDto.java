package org.proj.interviewtask.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.proj.interviewtask.domain.AnimalType;

@Getter
@Setter
public class AnimalDto {
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Type of animal cannot be empty")
    private AnimalType animalType;
}
