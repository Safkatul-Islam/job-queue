package com.example.jobqueue.repository;

import com.example.jobqueue.model.Job;
import com.example.jobqueue.model.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JobRepository extends JpaRepository<Job, UUID> {
    List<Job> findByStatus(JobStatus status);
    Optional<Job> findFirstByStatusOrderByCreatedAtAsc(JobStatus status);
}
