package org.example;

public class Main {
    public static void main(String[] args) {
      Cliente cliente = new Cliente("Gabrielle", "123457");
      ContaCorrente contaCorrente = new ContaCorrente(cliente, 23, 1000);
      ContaPoupanca contaPoupanca = new ContaPoupanca(cliente, 23, 1000);

     contaCorrente.depositar(1000);
     System.out.println(contaCorrente.getSaldo());
     contaCorrente.sacar(1000);
     System.out.println(contaCorrente.getSaldo());
     contaCorrente.verSaldo();

      contaPoupanca.renderJuros();
      System.out.println(contaPoupanca.getSaldo());
    }
}