// Ejercicio 7: Entrada Numerica

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese un numero: ");
            int numero = Integer.parseInt(scanner.nextLine());

            System.out.println("Numero ingresado correctamente: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un numero valido, no texto.");
        } finally {
            scanner.close();
        }
    }
}
