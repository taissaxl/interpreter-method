package org.example;

public class ValorServico implements InterpretadorServico {

    private double valor;

    public ValorServico(double valor) {
        this.valor = valor;
    }

    @Override
    public double interpretar() {
        return valor;
    }
}