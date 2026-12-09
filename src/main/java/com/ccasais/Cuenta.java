package com.ccasais;

public class Cuenta {

    private int saldo;

    public Cuenta(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized boolean retirar(int cantidad) {
        if (saldo >= cantidad) {// 1. comprobar
            saldo = saldo - cantidad;     // 2. actuar
            return true;
        }
        return false;
    }

    public synchronized void ingresar(int cantidad) {
        saldo = saldo + cantidad;
    }

    public boolean transferir(Cuenta destino, int cantidad) {
        Cuenta first = this;
        Cuenta second = destino;
        synchronized (first) {
            synchronized (second) {
                if (retirar(cantidad)) {
                    destino.ingresar(cantidad);
                    return true;
                }
                return false;
            }
        }
    }

    public int getSaldo() {
        return saldo;
    }
}
