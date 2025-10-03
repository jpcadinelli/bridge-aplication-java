package br.com.jpcadinelli.bridge_aplicacao_java;

public class PagamentoServico extends Pagamento {
    private static final double TAXA_SERVICO = 20.0;

    public PagamentoServico(ProcessadorPagamento processador) {
        super(processador);
    }

    @Override
    public double calcularPagamento(double valorBase) {
        double valorComTaxa = valorBase + TAXA_SERVICO;
        return processador.processar(valorComTaxa);
    }
}
