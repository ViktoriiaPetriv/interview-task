package org.proj.interviewtask.dtos;

public record ResponseDto(
        String error,
        int status,
        String message
) {
}
