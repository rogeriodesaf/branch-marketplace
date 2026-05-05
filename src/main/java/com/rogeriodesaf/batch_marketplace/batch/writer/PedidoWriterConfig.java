package com.rogeriodesaf.batch_marketplace.batch.writer;

import com.rogeriodesaf.batch_marketplace.entity.Pedido;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoWriterConfig
{
    @Bean
    public JpaItemWriter<Pedido> writer(EntityManagerFactory emf){
        JpaItemWriter<Pedido> writer = new JpaItemWriter<>(emf);
        writer.setEntityManagerFactory(emf);
        return writer;
    }
}
