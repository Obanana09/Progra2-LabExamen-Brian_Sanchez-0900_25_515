// Ejercicio 9: Numero Mayor

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        double numero1 = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese el segundo numero: ");
        double numero2 = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese el tercer numero: ");
        double numero3 = Double.parseDouble(scanner.nextLine());

        double mayor = numero1;
        if (numero2 > mayor) {
            mayor = numero2;
        }
        if (numero3 > mayor) {
            mayor = numero3;
        }

        System.out.println("El numero mayor es: " + mayor);

        scanner.close();
    }
}
