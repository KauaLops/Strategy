package concrete;


import strategy.PagamentoStrategy;

public class BoletoStrategy implements PagamentoStrategy {
    private static final double DESCONTO = 0.05;
    private static final double TAXA_FIXA = 2.00;

    @Override
    public double calcularTotal(double valorOriginal) {
        double comDesconto = valorOriginal * (1 - DESCONTO);
        return comDesconto + TAXA_FIXA;
    }
}