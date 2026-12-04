package com.ccasais;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainT {

    private static final int MOVEMENT = 10000;

    public static void main(String[] args) {
        Cuenta account1 = new Cuenta(MOVEMENT);
        Cuenta account2 = new Cuenta(MOVEMENT);

        Runnable tarea1 = () -> { for (int i = 0; i < MOVEMENT; i++) account1.transferir(account2, 1); };
        Runnable tarea2 = () -> { for (int i = 0; i < MOVEMENT; i++) account2.transferir(account1, 1); };

        long sTime = System.nanoTime();

        try (ExecutorService pool = Executors.newFixedThreadPool(MOVEMENT * 2)) {
            for (int i = 0; i < MOVEMENT; i++) {
                pool.submit(tarea1);
                pool.submit(tarea2);
            }
        }

        long fTime = System.nanoTime();

        System.out.println("Saldos restantes:\nCuenta 1" + account1.getSaldo() + "\nCuenta 2 " + account2.getSaldo());
        System.out.println("Tiempo de procesamiento: " + ((fTime - sTime) / 1000));

    }
}