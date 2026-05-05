package com.rogeriodesaf.batch_marketplace.batch.reader;

import com.rogeriodesaf.batch_marketplace.entity.Pedido;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.infrastructure.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoReaderConfig {

    @Bean
    public JpaPagingItemReader<Pedido> reader(EntityManagerFactory emf){

        JpaPagingItemReader<Pedido> reader = new JpaPagingItemReader<>(emf);

        reader.setQueryString(
                "SELECT p FROM Pedido p WHERE p.statusPedido = com.rogeriodesaf.batch_marketplace.entity.StatusPedido.PAGO"
        );

        reader.setPageSize(5);
        return reader;
    }
}
