package br.com.jpcadinelli.bridge_aplicacao_java;

public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    private static final double TAXA = 0.05; // 5% de taxa

    @Override
    public double processar(double valor) {
        return valor + (valor * TAXA);
    }
}
