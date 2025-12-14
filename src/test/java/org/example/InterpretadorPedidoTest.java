package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorPedidoTest {

    @Test
    void deveCalcularServicoBanho() {
        InterpretadorServico interpretador = new InterpretadorPedido("Banho");
        assertEquals(50.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularServicoTosaHigienica() {
        InterpretadorServico interpretador = new InterpretadorPedido("TosaHigienica");
        assertEquals(30.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularPacoteBanhoEUnhas() {
        InterpretadorServico interpretador = new InterpretadorPedido("Banho + Unhas");
        assertEquals(70.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularPacoteCompleto() {
        InterpretadorServico interpretador = new InterpretadorPedido("Banho + TosaEstetica + Unhas");
        assertEquals(130.0, interpretador.interpretar());
    }

    @Test
    void deveRetornarExcecaoElementoInvalido() {
        try {
            InterpretadorServico interpretador = new InterpretadorPedido("Banho + Vacina");
            assertEquals(100.0, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Serviço inválido: Vacina", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoInvalida() {
        try {
            InterpretadorServico interpretador = new InterpretadorPedido("Banho +");
            assertEquals(50.0, interpretador.interpretar());
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }
}