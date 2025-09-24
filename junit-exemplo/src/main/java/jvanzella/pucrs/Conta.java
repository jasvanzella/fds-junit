package jvanzella.pucrs;

public class Conta {
private double saldo;

public Conta(double saldo) {
    this.saldo = saldo;
}

// atividade 1
public Conta() {
    this.saldo = 0.0;
}

public double getSaldo() {
    return this.saldo;
}

public void setSaldo(double saldo) {
    this.saldo = saldo;
}

public void depositar(double valor) {
    saldo = saldo + valor;
}

public void sacar(double valor) {
    saldo = saldo - valor;
}

// atividade 2
public void transferir(Conta destino, double valor) {
    this.sacar(valor);
    destino.depositar(valor);
}

}