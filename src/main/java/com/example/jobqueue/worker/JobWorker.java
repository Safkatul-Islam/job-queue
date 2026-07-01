package com.example.jobqueue.worker;

import com.example.jobqueue.model.Job;
import com.example.jobqueue.model.JobStatus;
import com.example.jobqueue.processor.JobProcessor;
import com.example.jobqueue.repository.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JobWorker {

    private static final Logger log = LoggerFactory.getLogger(JobWorker.class);

    private final JobRepository jobRepository;
    private final Map<String, JobProcessor> processorMap;

    public JobWorker(JobRepository jobRepository, List<JobProcessor> processors) {
        this.jobRepository = jobRepository;
        this.processorMap = processors.stream()
                .collect(Collectors.toMap(JobProcessor::getJobType, p -> p));
        log.info("Worker started. Registered processors: {}", processorMap.keySet());
    }

    @Scheduled(fixedDelayString = "${job.worker.poll-interval-ms:5000}")
    public void poll() {
        Optional<Job> jobOpt = jobRepository
                .findFirstByStatusOrderByCreatedAtAsc(JobStatus.PENDING);
        if (jobOpt.isEmpty()) {
            return;
        }
        processJob(jobOpt.get());
    }

    private void processJob(Job job) {
        log.info("Picked up job {} of type {}", job.getId(), job.getJobType());
        job.setStatus(JobStatus.RUNNING);
        jobRepository.save(job);

        try {
            JobProcessor processor = processorMap.get(job.getJobType());
            if (processor == null) {
                throw new IllegalArgumentException(
                        "No processor registered for job type: " + job.getJobType()
                );
            }
            processor.process(job);
            job.setStatus(JobStatus.COMPLETED);
            jobRepository.save(job);
            log.info("Job {} completed successfully", job.getId());

        } catch (Exception e) {
            log.error("Job {} failed: {}", job.getId(), e.getMessage());
            job.setStatus(JobStatus.FAILED);
            job.setErrorMessage(e.getMessage());
            jobRepository.save(job);
        }
    }
}