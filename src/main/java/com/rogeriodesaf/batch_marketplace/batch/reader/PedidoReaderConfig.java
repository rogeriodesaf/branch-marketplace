package com.rogeriodesaf.batch_marketplace.batch.reader;

import com.rogeriodesaf.batch_marketplace.entity.Pedido;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.infrastructure.item.database.JpaCursorItemReader;
import org.springframework.batch.infrastructure.item.database.builder.JpaCursorItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoReaderConfig {

    @Bean
    public JpaCursorItemReader<Pedido> reader(EntityManagerFactory emf){

        return new JpaCursorItemReaderBuilder<Pedido>()
                .name("pedidoReader")
                .entityManagerFactory(emf)
                .queryString("""
                        SELECT p FROM Pedido p
                         WHERE p.statusPedido = com.rogeriodesaf.batch_marketplace.entity.StatusPedido.PAGO
                         ORDER BY p.id
                        """)
                .build();
        //JpaPagingItemReader<Pedido> reader = new JpaPagingItemReader<>(emf);

//        reader.setQueryString(
//                "SELECT p FROM Pedido p WHERE p.statusPedido = com.rogeriodesaf.batch_marketplace.entity.StatusPedido.PAGO"
//        );

        //reader.setPageSize(5);
        //return reader;
    }
}
