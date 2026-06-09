package br.edu.refactoring.classes;

import br.edu.refactoring.classes.strategydesconto.CalculadoraDesconto;
import br.edu.refactoring.classes.strategydesconto.DescontoComum;
import br.edu.refactoring.classes.strategydesconto.DescontoFuncionario;
import br.edu.refactoring.classes.strategydesconto.DescontoVip;

public class Main {

    public static void main(String[] args) {

        double valorCompra = 1000.0;

        CalculadoraDesconto comum =
                new CalculadoraDesconto(new DescontoComum());

        CalculadoraDesconto vip =
                new CalculadoraDesconto(new DescontoVip());

        CalculadoraDesconto funcionario =
                new CalculadoraDesconto(new DescontoFuncionario());

        System.out.println("Valor da compra: R$ " + valorCompra);

        System.out.println("Desconto Cliente Comum: R$ "
                + comum.calcular(valorCompra));

        System.out.println("Desconto Cliente VIP: R$ "
                + vip.calcular(valorCompra));

        System.out.println("Desconto Funcionário: R$ "
                + funcionario.calcular(valorCompra));

    }

}