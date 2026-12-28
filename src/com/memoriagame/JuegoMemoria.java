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

            tablero.descubrir(primera[0], primera[1]);
            tablero.mostrar();

            System.out.println("SEGUNDA casilla");
            int[] segunda = solicitarSegundaPosicion(tablero, primera);

            tablero.descubrir(segunda[0], segunda[1]);
            tablero.mostrar();

            intentos++;

            if (tablero.sonPareja(primera[0], primera[1],
                                  segunda[0], segunda[1]))
            {
                tablero.marcarParejaEncontrada(primera[0], primera[1],
                                                segunda[0], segunda[1]);

                parejasEncontradas++;
                puntuacion += 100;
            }

        }

    }

    private int[] solicitarSegundaPosicion(Tablero tablero, int[] primera) {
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
