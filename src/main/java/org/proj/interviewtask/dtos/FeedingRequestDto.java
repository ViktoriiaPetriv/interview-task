package org.proj.interviewtask.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FeedingRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String foodName;

    @NotBlank(message = "Type cannot be blank")
    private String foodType;
}
