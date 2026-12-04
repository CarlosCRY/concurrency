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

    public synchronized boolean ingresar(int cantidad) {
        if (saldo >= cantidad) {
            saldo = saldo + cantidad;
            return true;
        }
        return false;
    }

    public synchronized void transferir(Cuenta destino, int cantidad) {
        {
            retirar(cantidad);
            destino.ingresar(cantidad);
        }
    }

    public int getSaldo() {
        return saldo;
    }
}
