package com.rogeriodesaf.batch_marketplace.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;

@RestController
@RequestMapping("/batch")
public class BatchController {

    private final JobOperator jobOperator;
    private final Job job;

    public BatchController(JobOperator jobOperator, Job job) {
        this.jobOperator = jobOperator;
        this.job = job;
    }

    @PostMapping("/processar-pedidos")
    public String executarBatch() throws Exception {

        JobParameters parametros = new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())
                        .toJobParameters();
        JobExecution execution = jobOperator.start(job,parametros);


        return "Batch executado com sucesso. ExecutionId= " + execution.getId();
    }
}