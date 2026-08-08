// Ejercicio 12: Menu Basico

import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== MENU =====");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Seleccione una opcion: ");
        int opcion = Integer.parseInt(scanner.nextLine());

        if (opcion == 1 || opcion == 2) {
            System.out.print("Ingrese el primer numero: ");
            double numero1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese el segundo numero: ");
            double numero2 = Double.parseDouble(scanner.nextLine());

            switch (opcion) {
                case 1:
                    System.out.println("Resultado: " + (numero1 + numero2));
                    break;
                case 2:
                    System.out.println("Resultado: " + (numero1 - numero2));
                    break;
            }
        } else {
            System.out.println("Opcion invalida.");
        }

        scanner.close();
    }
}
