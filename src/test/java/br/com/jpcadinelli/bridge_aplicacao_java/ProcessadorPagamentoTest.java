package br.com.jpcadinelli.bridge_aplicacao_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProcessadorPagamentoTest {

    @Test
    void deveAdicionarTaxaCartaoCredito() {
        ProcessadorPagamento cartao = new ProcessadorCartaoCredito();
        double resultado = cartao.processar(100.0);
        assertEquals(105.0, resultado);
    }

    @Test
    void deveAplicarDescontoPix() {
        ProcessadorPagamento pix = new ProcessadorPix();
        double resultado = pix.processar(200.0);
        assertEquals(196.0, resultado);
    }
}
