package com.demo.sample.spring_batch_demo.job.example;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Configuration
public class ExampleConfig {

    JobRepository jobRepository;
    PlatformTransactionManager platformTransactionManager;
    String JOB_NAME = "exampleJob";
    String STEP_NAME = JOB_NAME + "Step";

    @Bean
    public Job exampleJob() {
        return new JobBuilder(JOB_NAME, jobRepository)
                .start(exampleStep())
//                .next()
                .build();
    }

    @Bean
    public Step exampleStep() {
        return new StepBuilder(STEP_NAME, jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    log.debug("Executing example step...");
                    return RepeatStatus.FINISHED;
                }, platformTransactionManager)
                .build();
    }


}
