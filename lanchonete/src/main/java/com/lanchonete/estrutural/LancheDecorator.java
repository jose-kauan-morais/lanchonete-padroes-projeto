package com.lanchonete.estrutural;


public abstract class LancheDecorator implements Lanche {

    protected final Lanche lanche;

    public LancheDecorator(Lanche lanche) {
        this.lanche = lanche;
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao();
    }

    @Override
    public double getPreco() {
        return lanche.getPreco();
    }
}
