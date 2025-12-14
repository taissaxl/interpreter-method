package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    @Test
    void deveCalcularContaTotalServicos() {
        Pet pet = new Pet();
        pet.setServicos("Banho + Unhas");

        assertEquals(70.0, pet.calcularConta());
    }
}