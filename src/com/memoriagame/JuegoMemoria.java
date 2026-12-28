package com.memoriagame;

import java.util.Scanner;

public class JuegoMemoria {

    private final Scanner scanner;
    private int intentos;
    private int parejasEncontradas;
    private int puntuacion;

    public JuegoMemoria() // constructor
    {
        scanner = new Scanner(System.in);
    }

    public void iniciar()
    {
        boolean jugarNuevamente;

        do
        {
            jugar();
            jugarNuevamente = preguntarRevancha();
        } while (jugarNuevamente);

        System.out.println();
        System.out.println("GRACIAS por jugar memoria.");
        System.out.println("¡HASTA la PROXIMA!!!");
    }

    private void jugar()
    {
        Tablero tablero = new Tablero();

        intentos = 0;
        parejasEncontradas = 0;
        puntuacion = 0;

        mostrarBienvenida();

        while (!tablero.todasLasParejasEncontradas())
        {
            tablero.mostrar();
            mostrarEstadisticas();

            System.out.println("PRIMERA casilla");
            int[] primera = solicitarPosicion(tablero);
        }

    }

    private void mostrarEstadisticas() {
    }

    private void mostrarBienvenida() {

    }

    private int[] solicitarPosicion(Tablero tablero) {
        return null;
    }

    private boolean preguntarRevancha() {
        return false;
    }
}
