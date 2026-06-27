package com.example.jobqueue.service;

import com.example.jobqueue.dto.JobRequest;
import com.example.jobqueue.model.Job;
import com.example.jobqueue.repository.JobRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job submitJob(JobRequest request) {
        Job job = new Job();
        job.setJobType(request.jobType());
        job.setPayload(request.payload());
        if (request.maxRetries() != null) {
            job.setMaxRetries(request.maxRetries());
        }
        return jobRepository.save(job);
    }
}
