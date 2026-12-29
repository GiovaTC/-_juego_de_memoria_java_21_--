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

                System.out.println("¡FELICIDADES! Encontraste una pareja!");
            } else
            {
                puntuacion = Math.max(0, puntuacion - 10);

                System.out.println("NO coinciden. INTENTA recordar sus posiciones!");

                // se deja un momento para observar los numeros.
                try
                {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("La pausa fue interrumpida!");
                }

                tablero.ocultar(primera[0], primera[1]);
                tablero.ocultar(segunda[0], segunda[1]);
            }

            System.out.println();
        }

        mostrarResultadoFinal();
        tablero.mostrar();
    }

    private void mostrarBienvenida()
    {
        System.out.println();
        System.out.println("====================================");
        System.out.println("       JUEGO DE MEMORIA");
        System.out.println("====================================");
        System.out.println("Encuentra las 8 parejas de numeros.");
        System.out.println("Ingresa una fila y una columna.");
        System.out.println("Las posiciones van del 1 al 4!");
        System.out.println("====================================");
    }

    private void mostrarEstadisticas()
    {
        System.out.println("INTENTOS: " + intentos
                + " | Parejas: " + parejasEncontradas + "/8"
                + " | Puntuacion: " + puntuacion);
        System.out.println();
    }

    private int[] solicitarPosicion(Tablero tablero)
    {
        while (true)
        {
            int fila = solicitarNumero("Fila (1-4): ") - 1;
            int columna = solicitarNumero("Columna (1-4): ") - 1;

            if (fila < 0 || fila >= 4 || columna < 0 || columna >= 4)
            {
                System.out.println("POSICION fuera del tablero. INTENTA DE nuevo!");
                continue;
            }

            if (!tablero.esSeleccionValida(fila, columna))
            {
                System.out.println("esa casilla ya esta Descubierta! Elige OTRA!");
                continue;
            }

            return new int[]{fila, columna};
        }
    }

    private int solicitarNumero(String mensaje) {
        while (true)
        {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try
            {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e)
            {
                System.out.println("entrada invalida. INGRESE un numero entero!");
            }
        }
    }

    private void mostrarResultadoFinal()
    {
        System.out.println();
        System.out.println("====================================");
        System.out.println("          ¡JUEGO COMPLETADO!");
        System.out.println("====================================");
        System.out.println("Parejas encontradas: " + parejasEncontradas);
        System.out.println("Intentos realizados: " + intentos);
        System.out.println("Puntuación final: " + puntuacion);

        if (intentos == 8)
        {
            System.out.println("EXCELENTE! encontraste todas las parejas sin errores!");
        }
        else if (intentos <= 12)
        {
            System.out.println("MUY bien! tienes una excelente memoria!");
        }
        else
        {
            System.out.println("BUEN trabajo puedes intentar mejorar tu RECORD!");
        }

        System.out.println("====================================");
    }

    private int[] solicitarSegundaPosicion(Tablero tablero, int[] primera)
    {
        while (true)
        {
            int[] segunda = solicitarPosicion(tablero);

            if (segunda[0] == primera[0] && segunda[1] == primera[1])
            {
                System.out.println("DEBES seleccionar una casilla diferente!");
                continue;
            }

            return segunda;
        }
    }

    private boolean preguntarRevancha()
    {
        while (true)
        {
            System.out.print("¿Deseas jugar nuevamente ? (S/N): ");
            String respuesta = scanner.nextLine().trim();

            if (respuesta.equalsIgnoreCase("S"))
            {
                return true;
            }

            if (respuesta.equalsIgnoreCase("N"))
            {
                return false;
            }

            System.out.println("RESPUESTA invalidad! escribe S o N!!");
        }
    }
}   
