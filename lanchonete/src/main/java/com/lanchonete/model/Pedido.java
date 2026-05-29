package com.lanchonete.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String cliente;
    private List<String> itens = new ArrayList<>();
    private String tamanho;
    private boolean temBebida;
    private boolean temSobremesa;
    private double preco;

    private Pedido() {}

    public String getCliente() { return cliente; }
    public List<String> getItens() { return itens; }
    public String getTamanho() { return tamanho; }
    public boolean isTemBebida() { return temBebida; }
    public boolean isTemSobremesa() { return temSobremesa; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return "Pedido{" +
                "cliente='" + cliente + '\'' +
                ", itens=" + itens +
                ", tamanho='" + tamanho + '\'' +
                ", temBebida=" + temBebida +
                ", temSobremesa=" + temSobremesa +
                ", preco=" + preco +
                '}';
    }


    public static class Builder {
        private final Pedido pedido = new Pedido();

        public Builder cliente(String nome) {
            pedido.cliente = nome;
            return this;
        }

        public Builder adicionarItem(String item) {
            pedido.itens.add(item);
            return this;
        }

        public Builder tamanho(String tamanho) {
            pedido.tamanho = tamanho;
            return this;
        }

        public Builder comBebida() {
            pedido.temBebida = true;
            return this;
        }

        public Builder comSobremesa() {
            pedido.temSobremesa = true;
            return this;
        }

        public Builder preco(double preco) {
            pedido.preco = preco;
            return this;
        }

        public Pedido build() {
            if (pedido.cliente == null || pedido.cliente.isBlank()) {
                throw new IllegalStateException("Pedido precisa ter um cliente.");
            }
            if (pedido.itens.isEmpty()) {
                throw new IllegalStateException("Pedido precisa ter ao menos um item.");
            }
            return pedido;
        }
    }
}
