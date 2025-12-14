package org.example;

public class Pet {

    private String servicos;

    public String getServicos() {
        return servicos;
    }

    public void setServicos(String servicos) {
        this.servicos = servicos;
    }

    public double calcularConta() {
        return PetShop.calcularPreco(this.servicos);
    }
}