package com.example.jobqueue.model;

public enum JobStatus {
    PENDING,
    RUNNING,
    COMPLETED,
    FAILED,
    DEAD_LETTER
}
