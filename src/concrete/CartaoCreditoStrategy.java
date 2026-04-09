package concrete;


import strategy.PagamentoStrategy;

public class CartaoCreditoStrategy implements PagamentoStrategy {
    private static final double TAXA = 0.05;

    @Override
    public double calcularTotal(double valorOriginal) {
        return valorOriginal * (1 + TAXA);
    }
}