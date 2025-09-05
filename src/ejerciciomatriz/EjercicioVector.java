package ejerciciomatriz;

import java.util.Scanner;

public class EjercicioVector {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // -------------- VECTORES ---------------- //

        // --- Ejercicio 1: Contar mayores de edad ---
        System.out.println("--- Ejercicio 1: Mayores de Edad ---");
        System.out.print("Cuantas edades quieres ingresar? ");
        int cantidadEdades = scanner.nextInt();

        int[] edades = new int[cantidadEdades];

        // Pedimos cada edad con un ciclo for.
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingresa la edad " + (i + 1) + ": ");
            edades[i] = scanner.nextInt();
        }

        // Contamos cuantos son mayores de edad
        int contadorMayores = 0;
        for (int i = 0; i < edades.length; i++) {
            if (edades[i] >= 18) {
                contadorMayores++; // Si es mayor o igual a 18, sumamos 1 al contador
            }
        }

        System.out.println("Total de personas mayores de edad: " + contadorMayores);
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 2: Buscar un número en el vector ---
        System.out.println("--- Ejercicio 2: Buscar un Número ---");
        System.out.print("Define el tamaño del vector: ");
        int tamanoVector = scanner.nextInt();

        int[] numeros = new int[tamanoVector];

        // Llenamos el vector.
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el número para la posición " + i + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("Ingresa un número para ver si está en el vector: ");
        int numeroBuscado = scanner.nextInt();

        boolean encontrado = false;
        int posicionEncontrada = -1; // Usamos -1 para saber si no lo encontramos

        // Buscamos el número.
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numeroBuscado) {
                encontrado = true;
                posicionEncontrada = i;
                break; // Si lo encontramos, rompemos el ciclo para no seguir buscando.
            }
        }

        if (encontrado) {
            System.out.println("El número " + numeroBuscado + " se encuentra en la posición: " + posicionEncontrada);
        } else {
            System.out.println("El número " + numeroBuscado + " no está en el vector.");
        }
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 3: Multiplicar por dos ---
        System.out.println("--- Ejercicio 3: Multiplicar por Dos ---");
        System.out.print("Cuantos elementos tendrá el vector? ");
        int cantidadElementos = scanner.nextInt();
        int[] valores = new int[cantidadElementos];

        // Llenamos el vector
        for (int i = 0; i < valores.length; i++) {
            System.out.print("Ingresa el valor " + (i + 1) + ": ");
            valores[i] = scanner.nextInt();
        }

        // Mostramos cada valor y su doble.
        System.out.println("Mostrando cada valor multiplicado por dos:");
        for (int i = 0; i < valores.length; i++) {
            int resultado = valores[i] * 2;
            System.out.println("El valor " + valores[i] + " x 2 es: " + resultado);
        }
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 4: Temperatura más alta y más baja ---
        System.out.println("--- Ejercicio 4: Temperaturas ---");
        System.out.print("Cuantas temperaturas vas a registrar? ");
        int cantidadTemps = scanner.nextInt();
        double[] temperaturas = new double[cantidadTemps];

        // Llenamos el vector con las temperaturas.
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Ingresa la temperatura " + (i + 1) + ": ");
            temperaturas[i] = scanner.nextDouble();
        }

        // Suponemos que la primera temperatura es la más alta y la más baja para empezar a comparar.
        double tempAlta = temperaturas[0];
        double tempBaja = temperaturas[0];
        int posAlta = 0;
        int posBaja = 0;

        // Recorremos el vector para encontrar la más alta y la más baja.
        for (int i = 1; i < temperaturas.length; i++) {
            // Comparamos para encontrar la más alta.
            if (temperaturas[i] > tempAlta) {
                tempAlta = temperaturas[i];
                posAlta = i;
            }
            // Comparamos para encontrar la más baja.
            if (temperaturas[i] < tempBaja) {
                tempBaja = temperaturas[i];
                posBaja = i;
            }
        }

        System.out.println("La temperatura más alta es: " + tempAlta + " y estaba en la posición " + posAlta);
        System.out.println("La temperatura más baja es: " + tempBaja + " y estaba en la posición " + posBaja);
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 5: Nombres en orden inverso ---
        System.out.println("--- Ejercicio 5: Nombres en Orden Inverso ---");
        System.out.print("Cuantos nombres quieres guardar? ");
        int cantidadNombres = scanner.nextInt();
        scanner.nextLine(); 

        String[] nombres = new String[cantidadNombres];

        // Guardamos los nombres
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Ingresa el nombre " + (i + 1) + ": ");
            nombres[i] = scanner.nextLine();
        }

        // Mostramos los nombres en orden inverso.
        System.out.println("\nLista de nombres en orden inverso:");
        // Empezamos el ciclo desde la última posición (nombres.length - 1) y vamos hacia atrás del ciclo
        for (int i = nombres.length - 1; i >= 0; i--) {
            System.out.println(nombres[i]);
        }

        
        // -------------- MATRICES ---------------- //
        
        // --- Ejercicio 6: Suma de todos los elementos ---
        System.out.println("--- Ejercicio 6: Suma de la Matriz ---");
        System.out.print("Cuantas filas tendrá la matriz? ");
        int filas = scanner.nextInt();
        System.out.print("Cuantas columnas tendrá la matriz? ");
        int columnas = scanner.nextInt();

        // Creamos la matriz
        int[][] matrizSuma = new int[filas][columnas];
        int sumaTotal = 0;

        System.out.println("Ingresa los valores de la matriz:");
        // Usamos dos ciclos FOR, uno para las filas y otro para las columnas.
        for (int i = 0; i < filas; i++) { // Este recorre las filas.
            for (int j = 0; j < columnas; j++) { // Este recorre las columnas de cada fila.
                System.out.print("Valor para la posicion [" + i + "][" + j + "]: ");
                matrizSuma[i][j] = scanner.nextInt();
                sumaTotal += matrizSuma[i][j]; // Sumamos el valor ingresado al total.
            }
        }

        System.out.println("La suma de todos los elementos de la matriz es: " + sumaTotal);
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 7: Contar pares e impares ---
        System.out.println("--- Ejercicio 7: Contar Pares e Impares ---");
        System.out.print("Define el número de filas: ");
        int filasPares = scanner.nextInt();
        System.out.print("Define el número de columnas: ");
        int colsPares = scanner.nextInt();

        int[][] matrizParesImpares = new int[filasPares][colsPares];
        int contadorPares = 0;
        int contadorImpares = 0;

        System.out.println("Ingresa los valores:");
        for (int i = 0; i < filasPares; i++) {
            for (int j = 0; j < colsPares; j++) {
                System.out.print("Dato para [" + i + "][" + j + "]: ");
                matrizParesImpares[i][j] = scanner.nextInt();

                // Verificamos si es par o impar con el operador
                if (matrizParesImpares[i][j] % 2 == 0) {
                    contadorPares++;
                } else {
                    contadorImpares++;
                }
            }
        }

        System.out.println("En la matriz hay " + contadorPares + " números pares.");
        System.out.println("Y hay " + contadorImpares + " números impares.");
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 8: Invertir las filas ---
        System.out.println("--- Ejercicio 8: Invertir Filas ---");
        System.out.print("Número de filas: ");
        int filasInvertir = scanner.nextInt();
        System.out.print("Número de columnas: ");
        int colsInvertir = scanner.nextInt();

        int[][] matrizInvertir = new int[filasInvertir][colsInvertir];

        System.out.println("Ingresa los valores:");
        for (int i = 0; i < filasInvertir; i++) {
            for (int j = 0; j < colsInvertir; j++) {
                System.out.print("Valor para [" + i + "][" + j + "]: ");
                matrizInvertir[i][j] = scanner.nextInt();
            }
        }

        // Mostramos la matriz original.
        System.out.println("\nMatriz Original:");
        for (int i = 0; i < filasInvertir; i++) {
            for (int j = 0; j < colsInvertir; j++) {
                System.out.print(matrizInvertir[i][j] + "\t"); // \t es para tabular y que se vea ordenado.
            }
            System.out.println(); // Salto de línea para la siguiente fila.
        }

        // Mostramos la matriz con las filas invertidas.
        System.out.println("\nMatriz con Filas Invertidas:");
        for (int i = 0; i < filasInvertir; i++) {
            // Este 'for' interno va hacia atrás, desde la última columna a la primera.
            for (int j = colsInvertir - 1; j >= 0; j--) {
                System.out.print(matrizInvertir[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 9: Matriz Simétrica ---
        System.out.println("--- Ejercicio 9: Matriz Simétrica ---");
        System.out.print("Ingresa el tamaño de la matriz cuadrada (n x n): ");
        int n = scanner.nextInt();

        int[][] matrizSimetrica = new int[n][n];
        boolean esSimetrica = true; // Colocamos true a la matriz

        System.out.println("Ingresa los valores de la matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Valor para [" + i + "][" + j + "]: ");
                matrizSimetrica[i][j] = scanner.nextInt();
            }
        }

        // Comparamos si matriz[i][j] es igual a matriz[j][i].
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrizSimetrica[i][j] != matrizSimetrica[j][i]) {
                    esSimetrica = false;
                    break; // Si encontramos una diferencia, ya no es simétrica y rompemos el ciclo.
                }
            }
            if (!esSimetrica) {
                break; // Si es falsa, salimos también del ciclo de las filas.
            }
        }

        if (esSimetrica) {
            System.out.println("La matriz SÍ es simétrica.");
        } else {
            System.out.println("La matriz NO es simétrica.");
        }
        System.out.println("\n---------------------------------------\n");

        // --- Ejercicio 10: Promedio de cada columna ---
        System.out.println("--- Ejercicio 10: Promedio por Columna ---");
        System.out.print("Indica el número de filas: ");
        int filasProm = scanner.nextInt();
        System.out.print("Indica el número de columnas: ");
        int colsProm = scanner.nextInt();

        int[][] matrizPromedio = new int[filasProm][colsProm];

        System.out.println("Ingresa los valores:");
        for (int i = 0; i < filasProm; i++) {
            for (int j = 0; j < colsProm; j++) {
                System.out.print("Dato [" + i + "][" + j + "]: ");
                matrizPromedio[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nCalculando promedios...");
        // Recorremos primero las columnas (el 'for' de 'j' va afuera).
        for (int j = 0; j < colsProm; j++) {
            double sumaColumna = 0;
            // Luego, para cada columna, recorremos todas sus filas.
            for (int i = 0; i < filasProm; i++) {
                sumaColumna += matrizPromedio[i][j];
            }
            double promedio = sumaColumna / filasProm;
            System.out.println("El promedio de la columna " + j + " es: " + promedio);
        }

        scanner.close();
    }

}
