package com.example.jobqueue.processor;

import com.example.jobqueue.model.Job;

public interface JobProcessor {
    String getJobType();
    void process(Job job) throws Exception;
}
