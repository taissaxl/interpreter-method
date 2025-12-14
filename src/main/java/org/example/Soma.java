package org.example;

public class Soma implements InterpretadorServico {

    private double x;
    private double y;

    public Soma(InterpretadorServico elementoEsquerda, InterpretadorServico elementoDireita) {
        x = elementoEsquerda.interpretar();
        y = elementoDireita.interpretar();
    }

    @Override
    public double interpretar() {
        return x + y;
    }
}