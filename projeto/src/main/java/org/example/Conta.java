package org.example;

public class Conta {

    private Cliente cliente;
    private int numeroConta;
    private double saldo;

    public Conta(Cliente cliente, int numeroConta, double saldo) {
        this.cliente = cliente;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double setSaldo(double saldo) {
        this.saldo = saldo;
        return saldo;
    }

    public void sacar(double valor) {
        saldo -= valor;
        setSaldo(saldo);
    }

    public void depositar(double valor){
        saldo += valor;
        setSaldo(saldo);
    }

    public void verSaldo() {
        System.out.println("Seu saldo atual é " + getSaldo());
    }

}
