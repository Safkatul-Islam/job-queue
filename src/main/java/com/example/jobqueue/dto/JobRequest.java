package com.example.jobqueue.dto;

public record JobRequest(
        String jobType,
        String payload,
        Integer maxRetries
) {
}
