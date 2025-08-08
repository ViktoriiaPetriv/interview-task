package org.proj.interviewtask.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class GoatDto {
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    private boolean alive;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    private Long eatenByLionId;
    private List<Long> eatenGrassIds;
}
