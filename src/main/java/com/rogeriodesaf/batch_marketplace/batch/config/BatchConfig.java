package com.rogeriodesaf.batch_marketplace.batch.config;


import com.rogeriodesaf.batch_marketplace.entity.Pedido;
import com.rogeriodesaf.batch_marketplace.batch.processor.PedidoProcessor;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public Job job(JobRepository jobRepository, Step step){
        return new JobBuilder("processarPedidosJob", jobRepository)
                .start(step)
                .build();
    }

    @Bean
    public Step step(JobRepository jobRepository,
                     PlatformTransactionManager transactionManager,
                    // JpaPagingItemReader<Pedido> reader,
                     ItemReader<Pedido> reader,
                     PedidoProcessor processor,
                     JpaItemWriter<Pedido> writer){

        return new StepBuilder("stepProcessarPedidos", jobRepository)
                .<Pedido, Pedido>chunk(5)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .transactionManager(transactionManager)
                .build();
    }
}
