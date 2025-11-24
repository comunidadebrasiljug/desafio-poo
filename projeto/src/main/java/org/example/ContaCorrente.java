package org.example;

public class ContaCorrente extends  Conta{

    public ContaCorrente(Cliente cliente, int numeroConta, double saldo) {
        super(cliente, numeroConta, saldo);
    }


    @Override
    public void sacar(double valor) {
        double v = this.getSaldo() - valor * 0.5;
        this.setSaldo(v);
    }


}
