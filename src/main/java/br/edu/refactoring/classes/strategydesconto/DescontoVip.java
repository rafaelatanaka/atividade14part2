package br.edu.refactoring.classes.strategydesconto;

public class DescontoVip implements DescontoStrategy {

    @Override
    public double calcularDesconto(double valorCompra) {
        return valorCompra * 0.10;
    }

}