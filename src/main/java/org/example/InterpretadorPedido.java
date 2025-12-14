package org.example;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class InterpretadorPedido implements InterpretadorServico {

    private InterpretadorServico interpretadorInicial;

    private final double PRECO_BANHO = 50.0;
    private final double PRECO_TOSA_HIGIENICA = 30.0;
    private final double PRECO_TOSA_ESTETICA = 60.0;
    private final double PRECO_UNHAS = 20.0;

    public InterpretadorPedido(String contexto) {
        Stack<InterpretadorServico> pilhaInterpretadores = new Stack<>();
        List<String> elementos = Arrays.asList(contexto.split(" "));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();

            if (elemento.equals("+")) {
                if (!iterator.hasNext())
                    throw new IllegalArgumentException("Expressão inválida");

                InterpretadorServico elementoEsquerda = pilhaInterpretadores.pop();
                String nomeProximoServico = iterator.next();
                InterpretadorServico elementoDireita = criarServico(nomeProximoServico);

                Soma interpretador = new Soma(elementoEsquerda, elementoDireita);
                pilhaInterpretadores.push(new ValorServico(interpretador.interpretar()));
            } else {
                pilhaInterpretadores.push(criarServico(elemento));
            }
        }
        interpretadorInicial = pilhaInterpretadores.pop();
    }

    private ValorServico criarServico(String nomeServico) {
        switch (nomeServico) {
            case "Banho":
                return new ValorServico(PRECO_BANHO);
            case "TosaHigienica":
                return new ValorServico(PRECO_TOSA_HIGIENICA);
            case "TosaEstetica":
                return new ValorServico(PRECO_TOSA_ESTETICA);
            case "Unhas":
                return new ValorServico(PRECO_UNHAS);
            default:
                throw new IllegalArgumentException("Serviço inválido: " + nomeServico);
        }
    }

    @Override
    public double interpretar() {
        return interpretadorInicial.interpretar();
    }
}