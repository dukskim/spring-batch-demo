package com.demo.sample.spring_batch_demo.scheduler.example;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ExampleScheduler {

    JobLauncher jobLauncher;
    JobRegistry jobRegistry;

    @Scheduled(cron = "0/10 * * * * *") // 10초마다
    @SchedulerLock(name = "ExampleBatchJobLock", lockAtMostFor = "PT1M")  // 최대 1분동안 잠금
//    @SchedulerLock(name = "ExampleBatchJobLock", lockAtLeastFor = "PT1M", lockAtMostFor = "PT1M")  // - Job이 10초 만에 끝나더라도 Lock은 최소 1분간 유지됨, - Job이 5분을 초과하면 Lock은 최대 5분까지만 유지됨
    public void runJob() throws Exception {
        JobParameters params = new JobParametersBuilder()
                .addString("runTime", LocalDateTime.now().toString())
                .toJobParameters();

        log.debug("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

        jobLauncher.run(jobRegistry.getJob("exampleJob"), params);
    }

}
