package domain;


import strategy.PagamentoStrategy;

public class Pedido {
    private double valor;
    private PagamentoStrategy estrategiaPagamento;


    public Pedido(double valor, PagamentoStrategy estrategiaPagamento) {
        this.valor = valor;
        this.estrategiaPagamento = estrategiaPagamento;
    }


    public double calcularTotal() {
        return estrategiaPagamento.calcularTotal(valor);
    }


    public void alterarEstrategia(PagamentoStrategy novaEstrategia) {
        this.estrategiaPagamento = novaEstrategia;
    }


    public double getValor() {
        return valor;
    }
}