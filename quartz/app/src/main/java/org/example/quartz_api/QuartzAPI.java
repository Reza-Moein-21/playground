/*

Quartz APIs:
- Scheduler: This is main interface to interact with QuartzScheduler
- Job: An interface to be implementing a Business logic of a Job through execute method
- JobDetail: An instance of this interface , used to define a Job
- Trigger: Define schedule logic for Jobs
- JobBuilder: Used to define an instance of a JobDetail interface
- TriggerBuilder: Used to define an instance of a Trigger interface
*/


import org.example.quartz_api.GreetingJob;
import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

final Logger logger = LoggerFactory.getLogger(this.getClass());


/*
A Scheduler is created from SchedulerFactor.
By using this interface, we can add,remove or list JobDetails/Trigger.
*/
Scheduler createScheduler() {
    try {
        Properties schedulerConfig = new Properties();
        schedulerConfig.load(this.getClass().getResourceAsStream("/quartz.properties"));
        SchedulerFactory schedulerFactory = new StdSchedulerFactory(schedulerConfig);
        return schedulerFactory.getScheduler();
    } catch (IOException | SchedulerException e) {
        throw new RuntimeException(e);
    }

}

/**
 * This is definition of A Job. in this case {greetingJob}.
 * Using this, we can set a description,Identity and Data to a Job
 */
JobDetail greetingJobDetail() {
    JobDataMap jobDataMap = new JobDataMap();
    jobDataMap.put("username", "Reza");
    return JobBuilder
            .newJob(GreetingJob.class)
            .withDescription("Greeting JobDetail")
            .withIdentity("Greeting-jobId", "Group1")
            .setJobData(jobDataMap)
            .build();
}

/*

 */
Trigger every5SecTrigger() {
    return TriggerBuilder
            .newTrigger()
            .withDescription("A Trigger that scheduled for every 5 second")
            .withSchedule(SimpleScheduleBuilder.repeatSecondlyForever(5))
            .build();
}


void main(String[] args) {
    Scheduler scheduler = createScheduler();

    try {
        scheduler.scheduleJob(greetingJobDetail(), every5SecTrigger());
        scheduler.start();
        TimeUnit.SECONDS.sleep(10);
        scheduler.shutdown();
    } catch (SchedulerException | InterruptedException e) {
        throw new RuntimeException(e);
    }

}
