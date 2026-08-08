// Ejercicio 8: Promedio de Notas

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[5];
        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = Double.parseDouble(scanner.nextLine());
            suma += notas[i];
        }

        double promedio = suma / notas.length;
        System.out.println("Promedio de notas: " + promedio);

        scanner.close();
    }
}
