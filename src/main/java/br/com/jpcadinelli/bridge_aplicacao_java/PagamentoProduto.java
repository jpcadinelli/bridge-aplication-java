package br.com.jpcadinelli.bridge_aplicacao_java;

public class PagamentoProduto extends Pagamento {
    public PagamentoProduto(ProcessadorPagamento processador) {
        super(processador);
    }

    @Override
    public double calcularPagamento(double valorBase) {
        return processador.processar(valorBase);
    }
}
