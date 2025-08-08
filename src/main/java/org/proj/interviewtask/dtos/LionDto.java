package org.proj.interviewtask.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.proj.interviewtask.models.Cow;
import org.proj.interviewtask.models.Goat;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LionDto {
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;
    private boolean alive;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    private List<Cow> eatenCows;
    private List<Goat> eatenGoats;
}
