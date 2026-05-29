package com.lanchonete.comportamental;


public class Caixa implements ObservadorDePedido {
    @Override
    public void atualizar(String status, String cliente) {
        System.out.println("[Caixa] Pedido de " + cliente + " → " + status);
    }
}
