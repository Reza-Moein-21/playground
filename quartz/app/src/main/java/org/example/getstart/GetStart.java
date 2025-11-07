import org.example.getstart.MyJob;
import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

final Logger logger = LoggerFactory.getLogger(this.getClass());

void main() {
    try {
        // Grab the Scheduler instance from the Factory
        Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();


        JobDetail job = JobBuilder
                .newJob(MyJob.class)
                .withIdentity("job1", "group1")
                .build();
        logger.info("Job Details stuped:{}", job);

        Trigger trigger = TriggerBuilder
                .newTrigger()
                .withIdentity("trigger1", "group1")
                .startNow()
                .withSchedule(SimpleScheduleBuilder
                        .simpleSchedule()
                        .withIntervalInSeconds(5)
                        .repeatForever()
                )
                .build();
        logger.info("Trigger stuped:{}", trigger);

        scheduler.scheduleJob(job, trigger);

        // and start it off
        scheduler.start();

        TimeUnit.SECONDS.sleep(30);
        scheduler.shutdown();

    } catch (SchedulerException | InterruptedException se) {
        logger.error(se.getMessage());
    }

}
