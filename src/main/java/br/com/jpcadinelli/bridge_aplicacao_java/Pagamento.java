package br.com.jpcadinelli.bridge_aplicacao_java;

public abstract class Pagamento {
    protected ProcessadorPagamento processador;

    public Pagamento(ProcessadorPagamento processador) {
        this.processador = processador;
    }

    public abstract double calcularPagamento(double valorBase);
}
