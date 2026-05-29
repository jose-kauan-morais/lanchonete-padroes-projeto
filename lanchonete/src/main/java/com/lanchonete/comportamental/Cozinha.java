package com.lanchonete.comportamental;

import java.util.ArrayList;
import java.util.List;


public class Cozinha {

    private final List<ObservadorDePedido> observadores = new ArrayList<>();
    private String statusAtual;

    public void registrar(ObservadorDePedido obs) {
        observadores.add(obs);
    }

    public void remover(ObservadorDePedido obs) {
        observadores.remove(obs);
    }

    public void atualizarStatus(String novoStatus, String cliente) {
        this.statusAtual = novoStatus;
        System.out.println("\n[Cozinha] Status atualizado: " + novoStatus);
        notificarTodos(cliente);
    }

    private void notificarTodos(String cliente) {
        for (ObservadorDePedido obs : observadores) {
            obs.atualizar(statusAtual, cliente);
        }
    }
}
