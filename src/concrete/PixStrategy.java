package concrete;


import strategy.PagamentoStrategy;

public class PixStrategy implements PagamentoStrategy {
    private static final double DESCONTO = 0.10;

    @Override
    public double calcularTotal(double valorOriginal) {
        return valorOriginal * (1 - DESCONTO);
    }
}