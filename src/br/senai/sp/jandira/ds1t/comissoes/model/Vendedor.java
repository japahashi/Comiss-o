package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeDoVendedor;
    double totalDeVendas;
    double percentualComissao;
    double valorComissao;

    public void coletarDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("** CALCULADORA DE COMISSÕES **");
        System.out.println("------------------------------");
        System.out.println("Nome do vendedor");
        nomeDoVendedor = leitor.nextLine();
        System.out.println("Total de vendas do(a) " + nomeDoVendedor + ";");
        totalDeVendas = leitor.nextDouble();
        calcularComissao();
    }

    public void calcularComissao(){
        if (totalDeVendas < 20000){

            percentualComissao = 5;
        } else {
            percentualComissao = 10;

    }
        valorComissao = totalDeVendas * percentualComissao / 100;
        exibirDados();
}
public void  exibirDados (){

    System.out.println("---------------------------");
    System.out.println("NOME DO VENDEDOR: " + nomeDoVendedor);
    System.out.println("TOTALDE VENDAS: R$" + totalDeVendas);
    System.out.println("PERCENTUAL DE COMISSÃO: " + percentualComissao);
    System.out.println("VALOR DA COMISSÃO: " + valorComissao);

    }
}
