package br.edu.refactoring.classes.strategydesconto;

public class CalculadoraDesconto {

    private DescontoStrategy strategy;

    public CalculadoraDesconto(DescontoStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcular(double valorCompra) {
        return strategy.calcularDesconto(valorCompra);
    }

}