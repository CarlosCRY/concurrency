package com.ccasais;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainL {

    private static final int NUMBERS = 50000;
    public static void main(String[] args) {

        List<Integer> lista = Collections.synchronizedList(new ArrayList<>());

        Runnable tarea = () -> {
            for (int i = 0; i < NUMBERS; i++) {
                synchronized (lista) {
                    if (!lista.contains(i)) {
                        lista.add(i);
                    }
                }
            }
        };

        long sTime = System.nanoTime();

        try (ExecutorService pool = Executors.newFixedThreadPool(2)){
            for (int i = 0; i < 2; i++) {
                pool.submit(tarea);
            }
        }

        long fTime = System.nanoTime();

        System.out.println("Entradas lista: " + lista.size());
        System.out.println("Distintos: " + new HashSet<>(lista).size());
        System.out.println("Tiempo de procesamiento: " + ((fTime - sTime) / 1000));
    }
}