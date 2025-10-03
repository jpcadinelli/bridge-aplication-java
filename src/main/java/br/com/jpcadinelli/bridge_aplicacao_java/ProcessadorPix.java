package br.com.jpcadinelli.bridge_aplicacao_java;

public class ProcessadorPix implements ProcessadorPagamento {
    private static final double DESCONTO = 0.02; // 2% de desconto

    @Override
    public double processar(double valor) {
        return valor - (valor * DESCONTO);
    }
}
