package com.lanchonete.estrutural;

// Lanche base (componente concreto)
public class LancheSimples implements Lanche {

    @Override
    public String getDescricao() {
        return "Hambúrguer simples";
    }

    @Override
    public double getPreco() {
        return 12.00;
    }
}
