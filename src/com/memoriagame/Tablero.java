package com.memoriagame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tablero {

    private static final int FILAS = 4;
    private static final int COLUMNAS = 4;

    private final int[][] numeros;
    private final boolean[][] descubiertas;
    private final boolean[][] encontradas;

    public Tablero()
    {
        numeros = new int[FILAS][COLUMNAS];
        descubiertas = new boolean[FILAS][COLUMNAS];
        encontradas = new boolean[FILAS][COLUMNAS];

        generarNumeros();
    }

    private void generarNumeros()
    {
        List<Integer> valores = new ArrayList<>();

        //cada numero aparece exactamente dos veces!
        for (int numero = 1; numero <= 8; numero++)
        {
            valores.add(numero);
            valores.add(numero);
        }

        Collections.shuffle(valores);

        int indice = 0;
        for (int fila = 0; fila < FILAS; fila++)
        {
            for (int columna = 0; columna < COLUMNAS; columna++)
            {
                numeros[fila][columna] = valores.get(indice++);
            }
        }
    }

    public void mostrar()
    {
        System.out.println();
        System.out.println("             TABLERO DE MEMORIA");
        System.out.println("       1    2    3    4");
        System.out.println("     +----+----+----+----+");

        for (int fila = 0; fila < FILAS; fila++)
        {
            System.out.print("  " + (fila + 1) + "  |");

            for (int columna = 0; columna < COLUMNAS; columna++)
            {
                if (descubiertas[fila][columna] || encontradas[fila][columna])
                {
                    System.out.printf(" %2d |", numeros[fila][columna]);
                }
                else
                {
                    System.out.print("  ? |");
                }
            }

            System.out.println();
            System.out.println("     +----+----+----+----+");
        }
        System.out.println();
    }

    public boolean esSeleccionValida(int fila, int columna)
    {
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS)
        {
            return false;
        }

        return !descubiertas[fila][columna]
                && !encontradas[fila][columna];
    }
    
}
