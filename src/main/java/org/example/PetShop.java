package org.example;

public class PetShop {

    public static double calcularPreco(String pedido) {
        InterpretadorServico interpretador = new InterpretadorPedido(pedido);
        return interpretador.interpretar();
    }
}