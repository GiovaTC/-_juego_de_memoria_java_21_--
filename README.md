# -_juego_de_memoria_java_21_-- :.
Juego de Memoria – Java 21:

<img width="800" height="600" alt="NGcZxTbDce7kFRXLbFzk9YeJb2TCZJt8xMAdsrreDTQVu-aodnU35C9uGHcGOHfkH_QpUlw53QBO_eb7Qq98Q0m9WGTxxuuxlq90M6AipoFx7zUfW8bjCwbR-ab41b2SpQj2RNGSm0zfE8Ysc2p7d_t_OSOFPSFQHS_aaYdxAB-6kx6mueJgZjmaGJ8HwZsh" src="https://github.com/user-attachments/assets/73b285a5-7866-4035-85ab-026e87ad309d" />

<img width="1279" height="1077" alt="image" src="https://github.com/user-attachments/assets/fa9f9e7d-d9a6-476a-ae86-b48505c727cb" />    

```

Juego de consola desarrollado en Java 21. El objetivo es encontrar las 8 parejas de números ocultas en un tablero de 4 × 4.
Características
- Tablero de 4 filas por 4 columnas.
- 8 parejas de números (del 1 al 8).
- Posiciones aleatorias en cada partida.
- Selección de casillas mediante fila y columna.
- Las parejas encontradas permanecen visibles.
- Control de intentos, parejas y puntuación.
- Validación de entradas.
- Opción para jugar nuevamente.
- No requiere librerías externas ni conexión a una base de datos.
Requisitos
- JDK 21.
- IntelliJ IDEA (Community o Ultimate).
- Consola o terminal.
Estructura del proyecto
JuegoMemoria/
├── src/
│   └── com/
│       └── memoriagame/
│           ├── com.memoriagame.Main.java
│           ├── JuegoMemoria.java
│           └── Tablero.java
├── README.md
└── .gitignore
En IntelliJ IDEA crea un proyecto Java con JDK 21 y agrega los tres archivos dentro del paquete com.memoriagame.
1. com.memoriagame.Main.java
package com.memoriagame;

public class com.memoriagame.Main {

    public static void main(String[] args) {
        JuegoMemoria juego = new JuegoMemoria();
        juego.iniciar();
    }
}
2. Tablero.java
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

    public Tablero() {
        numeros = new int[FILAS][COLUMNAS];
        descubiertas = new boolean[FILAS][COLUMNAS];
        encontradas = new boolean[FILAS][COLUMNAS];

        generarNumeros();
    }

    private void generarNumeros() {
        List<Integer> valores = new ArrayList<>();

        // Cada número aparece exactamente dos veces.
        for (int numero = 1; numero <= 8; numero++) {
            valores.add(numero);
            valores.add(numero);
        }

        Collections.shuffle(valores);

        int indice = 0;
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                numeros[fila][columna] = valores.get(indice++);
            }
        }
    }

    public void mostrar() {
        System.out.println();
        System.out.println("             TABLERO DE MEMORIA");
        System.out.println("       1    2    3    4");
        System.out.println("     +----+----+----+----+");

        for (int fila = 0; fila < FILAS; fila++) {
            System.out.print("  " + (fila + 1) + "  |");

            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (descubiertas[fila][columna] || encontradas[fila][columna]) {
                    System.out.printf(" %2d |", numeros[fila][columna]);
                } else {
                    System.out.print("  ? |");
                }
            }

            System.out.println();
            System.out.println("     +----+----+----+----+");
        }
        System.out.println();
    }

    public boolean esSeleccionValida(int fila, int columna) {
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            return false;
        }

        return !descubiertas[fila][columna]
                && !encontradas[fila][columna];
    }

    public void descubrir(int fila, int columna) {
        descubiertas[fila][columna] = true;
    }

    public void ocultar(int fila, int columna) {
        descubiertas[fila][columna] = false;
    }

    public boolean sonPareja(int fila1, int columna1,
                             int fila2, int columna2) {
        return numeros[fila1][columna1] == numeros[fila2][columna2];
    }

    public void marcarParejaEncontrada(int fila1, int columna1,
                                       int fila2, int columna2) {
        encontradas[fila1][columna1] = true;
        encontradas[fila2][columna2] = true;

        descubiertas[fila1][columna1] = false;
        descubiertas[fila2][columna2] = false;
    }

    public boolean todasLasParejasEncontradas() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (!encontradas[fila][columna]) {
                    return false;
                }
            }
        }

        return true;
    }

    public int obtenerNumero(int fila, int columna) {
        return numeros[fila][columna];
    }
}
3. JuegoMemoria.java
package com.memoriagame;

import java.util.Scanner;

public class JuegoMemoria {

    private final Scanner scanner;
    private int intentos;
    private int parejasEncontradas;
    private int puntuacion;

    public JuegoMemoria() {
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean jugarNuevamente;

        do {
            jugar();
            jugarNuevamente = preguntarRevancha();
        } while (jugarNuevamente);

        System.out.println();
        System.out.println("Gracias por jugar MEMORIA.");
        System.out.println("¡Hasta la próxima!");
    }

    private void jugar() {
        Tablero tablero = new Tablero();

        intentos = 0;
        parejasEncontradas = 0;
        puntuacion = 0;

        mostrarBienvenida();

        while (!tablero.todasLasParejasEncontradas()) {
            tablero.mostrar();
            mostrarEstadisticas();

            System.out.println("PRIMERA CASILLA");
            int[] primera = solicitarPosicion(tablero);

            tablero.descubrir(primera[0], primera[1]);
            tablero.mostrar();

            System.out.println("SEGUNDA CASILLA");
            int[] segunda = solicitarSegundaPosicion(tablero, primera);

            tablero.descubrir(segunda[0], segunda[1]);
            tablero.mostrar();

            intentos++;

            if (tablero.sonPareja(
                    primera[0], primera[1],
                    segunda[0], segunda[1])) {

                tablero.marcarParejaEncontrada(
                        primera[0], primera[1],
                        segunda[0], segunda[1]);

                parejasEncontradas++;
                puntuacion += 100;

                System.out.println("¡FELICIDADES! Encontraste una pareja.");
            } else {
                puntuacion = Math.max(0, puntuacion - 10);

                System.out.println("No coinciden. Intenta recordar sus posiciones.");

                // Se deja un momento para observar los números.
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("La pausa fue interrumpida.");
                }

                tablero.ocultar(primera[0], primera[1]);
                tablero.ocultar(segunda[0], segunda[1]);
            }

            System.out.println();
        }

        mostrarResultadoFinal();
        tablero.mostrar();
    }

    private void mostrarBienvenida() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("       JUEGO DE MEMORIA");
        System.out.println("====================================");
        System.out.println("Encuentra las 8 parejas de números.");
        System.out.println("Ingresa una fila y una columna.");
        System.out.println("Las posiciones van del 1 al 4.");
        System.out.println("====================================");
    }

    private void mostrarEstadisticas() {
        System.out.println("Intentos: " + intentos
                + " | Parejas: " + parejasEncontradas + "/8"
                + " | Puntuación: " + puntuacion);
        System.out.println();
    }

    private int[] solicitarPosicion(Tablero tablero) {
        while (true) {
            int fila = solicitarNumero("Fila (1-4): ") - 1;
            int columna = solicitarNumero("Columna (1-4): ") - 1;

            if (fila < 0 || fila >= 4 || columna < 0 || columna >= 4) {
                System.out.println("Posición fuera del tablero. Intenta de nuevo.");
                continue;
            }

            if (!tablero.esSeleccionValida(fila, columna)) {
                System.out.println("Esa casilla ya está descubierta. Elige otra.");
                continue;
            }

            return new int[]{fila, columna};
        }
    }

    private int[] solicitarSegundaPosicion(Tablero tablero, int[] primera) {
        while (true) {
            int[] segunda = solicitarPosicion(tablero);

            if (segunda[0] == primera[0]
                    && segunda[1] == primera[1]) {
                System.out.println("Debes seleccionar una casilla diferente.");
                continue;
            }

            return segunda;
        }
    }

    private int solicitarNumero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingresa un número entero.");
            }
        }
    }

    private void mostrarResultadoFinal() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("          ¡JUEGO COMPLETADO!");
        System.out.println("====================================");
        System.out.println("Parejas encontradas: " + parejasEncontradas);
        System.out.println("Intentos realizados: " + intentos);
        System.out.println("Puntuación final: " + puntuacion);

        if (intentos == 8) {
            System.out.println("¡Excelente! Encontraste todas las parejas sin errores.");
        } else if (intentos <= 12) {
            System.out.println("¡Muy bien! Tienes una excelente memoria.");
        } else {
            System.out.println("¡Buen trabajo! Puedes intentar mejorar tu récord.");
        }

        System.out.println("====================================");
    }

    private boolean preguntarRevancha() {
        while (true) {
            System.out.print("¿Deseas jugar nuevamente? (S/N): ");
            String respuesta = scanner.nextLine().trim();

            if (respuesta.equalsIgnoreCase("S")) {
                return true;
            }

            if (respuesta.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Respuesta inválida. Escribe S o N.");
        }
    }
}
4. Archivo .gitignore
# IntelliJ IDEA
.idea/
*.iml
out/

# Java
*.class

# Logs
*.log

# Sistema operativo
.DS_Store
Thumbs.db
5. Cómo ejecutar el proyecto en IntelliJ IDEA
1. Abrir IntelliJ IDEA.
2. Seleccionar New Project.
3. Nombre: JuegoMemoria.
4. Seleccionar JDK 21.
5. Crear el paquete com.memoriagame.
6. Crear las clases com.memoriagame.Main, JuegoMemoria y Tablero.
7. Copiar el código correspondiente en cada archivo.
8. Abrir com.memoriagame.Main.java.
9. Presionar el botón verde Run.
No necesitas instalar Maven, Gradle ni dependencias adicionales.
6. Ejemplo de ejecución
====================================
       JUEGO DE MEMORIA
====================================
Encuentra las 8 parejas de números.
Ingresa una fila y una columna.
Las posiciones van del 1 al 4.
====================================

             TABLERO DE MEMORIA
       1    2    3    4
     +----+----+----+----+
  1  |  ? |  ? |  ? |  ? |
     +----+----+----+----+
  2  |  ? |  ? |  ? |  ? |
     +----+----+----+----+
  3  |  ? |  ? |  ? |  ? |
     +----+----+----+----+
  4  |  ? |  ? |  ? |  ? |
     +----+----+----+----+

Intentos: 0 | Parejas: 0/8 | Puntuación: 0

PRIMERA CASILLA
Fila (1-4): 1
Columna (1-4): 2

SEGUNDA CASILLA
Fila (1-4): 3
Columna (1-4): 4

No coinciden. Intenta recordar sus posiciones.
Los números y las posiciones cambian aleatoriamente en cada partida.
7. Reglas y puntuación
Acción	Puntos
Encontrar una pareja	+100
No encontrar una pareja	-10
Puntuación mínima	0
Parejas necesarias para ganar	8
8. Conceptos de Java utilizados
- Clases y objetos.
- Encapsulamiento.
- Métodos y constructores.
- Arreglos bidimensionales.
- Listas (ArrayList).
- Colecciones (Collections.shuffle).
- Estructuras condicionales (if, else).
- Ciclos (while, for, do-while).
- Manejo de excepciones (try-catch).
- Entrada de datos con Scanner.
- Generación de posiciones aleatorias.
9. Resultado esperado
Al encontrar las ocho parejas, el programa muestra el resultado final con el número de intentos y la puntuación obtenida. El jugador puede iniciar una nueva partida o salir del programa.
Proyecto: Juego de Memoria
Lenguaje: Java 21
IDE: IntelliJ IDEA
Tipo: Aplicación de consola
Dependencias externas: Ninguna
