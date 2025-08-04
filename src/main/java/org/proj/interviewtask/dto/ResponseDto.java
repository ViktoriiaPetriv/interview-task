package org.proj.interviewtask.dto;

public record ResponseDto(
        String error,
        int status,
        String message
) {
}