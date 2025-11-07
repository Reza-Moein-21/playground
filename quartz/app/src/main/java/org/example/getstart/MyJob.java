package org.example.getstart;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public record MyJob() implements Job {

    @Override
    public void execute(JobExecutionContext jobContext) throws JobExecutionException {
        IO.println("Job Detail key: " + jobContext.getJobDetail().getKey());
        IO.println("My Job is running");
    }
}