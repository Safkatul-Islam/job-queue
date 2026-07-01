package com.example.jobqueue.processor;

import com.example.jobqueue.model.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailJobProcessor implements JobProcessor {

    private static final Logger log = LoggerFactory.getLogger(EmailJobProcessor.class);

    @Override
    public String getJobType() {
        return "SEND_EMAIL";
    }

    @Override
    public void process(Job job) throws Exception {
        log.info("Sending email for job {}. Payload: {}", job.getId(), job.getPayload());
        Thread.sleep(2000); // simulates a real network call to an email provider
        log.info("Email sent successfully for job {}", job.getId());
    }
}