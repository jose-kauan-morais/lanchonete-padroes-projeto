package com.lanchonete.estrutural;


public class ComQueijo extends LancheDecorator {

    public ComQueijo(Lanche lanche) {
        super(lanche);
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + Queijo";
    }

    @Override
    public double getPreco() {
        return lanche.getPreco() + 2.50;
    }
}
