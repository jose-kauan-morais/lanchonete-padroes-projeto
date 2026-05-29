package com.lanchonete.main;

import com.lanchonete.comportamental.*;
import com.lanchonete.estrutural.*;
import com.lanchonete.model.Pedido;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("  SISTEMA DE PEDIDOS — LANCHONETE");
        System.out.println("==============================================");

        // ----------------------------------------------------------
        // Antes: new Pedido("Maria", lista, "médio", true, false, 22.50)
        // ----------------------------------------------------------
        System.out.println("\n--- Montando pedido ---");

        Pedido pedido = new Pedido.Builder()
                .cliente("Maria")
                .adicionarItem("Hambúrguer")
                .adicionarItem("Fritas")
                .tamanho("médio")
                .comBebida()
                .preco(22.50)
                .build();

        System.out.println("Pedido criado: " + pedido);

        // ----------------------------------------------------------
        // Antes: LancheComQueijo, LancheComBacon, LancheComQueijoEBacon


        System.out.println("\n---  Montando lanche ---");

        Lanche lanche = new LancheSimples();
        System.out.println("Base:          " + lanche.getDescricao() + " | R$ " + lanche.getPreco());

        lanche = new ComQueijo(lanche);
        System.out.println("+ Queijo:      " + lanche.getDescricao() + " | R$ " + lanche.getPreco());

        lanche = new ComBacon(lanche);
        System.out.println("+ Bacon:       " + lanche.getDescricao() + " | R$ " + lanche.getPreco());

        // ----------------------------------------------------------
        // Antes: Cozinha chamava Caixa.notificar(), Entregador.notificar()


        System.out.println("\n---  Acompanhando status do pedido ---");

        Cozinha cozinha = new Cozinha();
        cozinha.registrar(new Caixa());
        cozinha.registrar(new DisplayCliente());
        cozinha.registrar(new Entregador());

        cozinha.atualizarStatus("EM PREPARO", pedido.getCliente());
        cozinha.atualizarStatus("PRONTO",     pedido.getCliente());

        System.out.println("\n==============================================");
        System.out.println("  FIM DA DEMONSTRAÇÃO");
        System.out.println("==============================================");
    }
}
