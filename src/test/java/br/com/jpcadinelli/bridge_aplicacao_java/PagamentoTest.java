package br.com.jpcadinelli.bridge_aplicacao_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PagamentoTest {

    @Test
    void deveCalcularPagamentoProdutoComCartao() {
        ProcessadorPagamento cartao = new ProcessadorCartaoCredito();
        Pagamento pagamento = new PagamentoProduto(cartao);

        double resultado = pagamento.calcularPagamento(100.0);
        assertEquals(105.0, resultado);
    }

    @Test
    void deveCalcularPagamentoProdutoComPix() {
        ProcessadorPagamento pix = new ProcessadorPix();
        Pagamento pagamento = new PagamentoProduto(pix);

        double resultado = pagamento.calcularPagamento(100.0);
        assertEquals(98.0, resultado);
    }

    @Test
    void deveCalcularPagamentoServicoComCartao() {
        ProcessadorPagamento cartao = new ProcessadorCartaoCredito();
        Pagamento pagamento = new PagamentoServico(cartao);

        double resultado = pagamento.calcularPagamento(200.0);
        // (200 + 20) = 220 → +5% = 231
        assertEquals(231.0, resultado);
    }

    @Test
    void deveCalcularPagamentoServicoComPix() {
        ProcessadorPagamento pix = new ProcessadorPix();
        Pagamento pagamento = new PagamentoServico(pix);

        double resultado = pagamento.calcularPagamento(200.0);
        // (200 + 20) = 220 → -2% = 215.6
        assertEquals(215.6, resultado);
    }
}
