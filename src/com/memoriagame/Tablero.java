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
        //
    }
}
