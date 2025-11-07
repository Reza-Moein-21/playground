package org.example.quartz_api;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;


/*
    An instance of Job interface must refer to actual business logic of a job.
    JobExecutionContext object , contains information about run time environment of Quartz.
    Such as Scheduler, JobDetail and Trigger information
 */
public class GreetingJob implements Job {
    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        IO.println("Greeting " + context.getJobDetail().getJobDataMap().get("username"));
    }
}
