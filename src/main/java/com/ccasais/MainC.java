package com.ccasais;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainC {

    private static final int RETIRE = 200;
    public static void main(String[] args) {
        Cuenta account = new Cuenta(1000);

        Runnable dameDinero = () -> {
            try {
                if (account.retirar(RETIRE)) {
                    System.out.println("Saldo retirado");
                } else {
                    System.out.println("No se pudo retirar saldo");
                };
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        long sTime = System.nanoTime();

        try (ExecutorService pool = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 10; i++) {
                pool.submit(dameDinero);
            }
        }

        long fTime = System.nanoTime();

        System.out.println("Saldo restante: " + account.getSaldo());
        System.out.println("Tiempo de procesamiento: " + ((fTime - sTime) / 1000));

    }
}