// Ejercicio 11: Clasificacion de Edad

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(scanner.nextLine());

        if (edad < 0) {
            System.out.println("Error: La edad no puede ser negativa.");
        } else if (edad <= 12) {
            System.out.println("Clasificacion: Nino");
        } else if (edad <= 17) {
            System.out.println("Clasificacion: Adolescente");
        } else {
            System.out.println("Clasificacion: Adulto");
        }

        scanner.close();
    }
}
