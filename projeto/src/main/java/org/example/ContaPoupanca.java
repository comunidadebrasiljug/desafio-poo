package org.example;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(Cliente cliente, int numeroConta, double saldo) {
        super(cliente, numeroConta, saldo);
    }

    public void renderJuros() {
        double rendimento = getSaldo() * 0.1;
        this.depositar(rendimento);

    }
}
