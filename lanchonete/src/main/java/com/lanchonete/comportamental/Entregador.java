package com.lanchonete.comportamental;


public class Entregador implements ObservadorDePedido {
    @Override
    public void atualizar(String status, String cliente) {
        if (status.equalsIgnoreCase("PRONTO")) {
            System.out.println("[Entregador] Indo buscar o pedido de " + cliente + "!");
        }
    }
}
