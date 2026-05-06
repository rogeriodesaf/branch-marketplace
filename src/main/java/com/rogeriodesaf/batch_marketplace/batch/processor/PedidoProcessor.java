package com.rogeriodesaf.batch_marketplace.batch.processor;

import com.rogeriodesaf.batch_marketplace.entity.Pedido;
import com.rogeriodesaf.batch_marketplace.entity.StatusPedido;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class PedidoProcessor implements ItemProcessor<Pedido,Pedido> {

    @Override
    public Pedido process(Pedido pedido){

        System.out.println("================================");
        System.out.println("PROCESSANDO PEDIDO ID: "+ pedido.getId());
        pedido.setStatusPedido(StatusPedido.ENVIADO);

        System.out.println("STATUS ALTERADO PARA ENVIADO");
        System.out.println("================================");
        //System.out.println("Pedido ID "+ pedido.getId()+ " alterado para enviado");
        return pedido;
    }
}
