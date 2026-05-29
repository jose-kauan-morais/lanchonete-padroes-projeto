package com.lanchonete.comportamental;


public class DisplayCliente implements ObservadorDePedido {
    @Override
    public void atualizar(String status, String cliente) {
        System.out.println("[Display] Sr(a). " + cliente + ", seu pedido está: " + status);
    }
}
