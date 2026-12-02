package com.ccasais;

public class Cuenta {

    private int saldo;

    public Cuenta(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized boolean retirar(int cantidad) throws InterruptedException{
        if (saldo >= cantidad) {
            Thread.sleep(50);// 1. comprobar
            saldo = saldo - cantidad;     // 2. actuar
            return true;
        }
        return false;
    }

    public int getSaldo() {
        return saldo;
    }
}