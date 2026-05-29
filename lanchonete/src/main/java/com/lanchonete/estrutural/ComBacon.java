package com.lanchonete.estrutural;


public class ComBacon extends LancheDecorator {

    public ComBacon(Lanche lanche) {
        super(lanche);
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + Bacon";
    }

    @Override
    public double getPreco() {
        return lanche.getPreco() + 3.00;
    }
}
