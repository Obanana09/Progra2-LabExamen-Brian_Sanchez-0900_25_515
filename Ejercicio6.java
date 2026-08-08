// Ejercicio 6: Division Segura

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese el primer numero: ");
            double numero1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese el segundo numero: ");
            double numero2 = Double.parseDouble(scanner.nextLine());

            if (numero2 == 0) {
                throw new ArithmeticException("No se puede dividir entre cero.");
            }

            double resultado = numero1 / numero2;
            System.out.println("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar valores numericos validos.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
