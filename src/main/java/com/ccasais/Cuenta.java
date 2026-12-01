package com.ccasais;

public class Cuenta {

    private int saldo;

    public Cuenta(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public boolean retirar(int cantidad) {
        if (saldo >= cantidad) {          // 1. comprobar
            saldo = saldo - cantidad;     // 2. actuar
            return true;
        }
        return false;
    }

    public int getSaldo() {
        return saldo;
    }
}
}
