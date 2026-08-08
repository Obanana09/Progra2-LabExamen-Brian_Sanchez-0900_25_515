// Ejercicio 15: Sistema de Empleados

abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del empleado no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public abstract double calcularPago();

    public void mostrarPago() {
        System.out.printf("%s (%s) - Pago: Q%.2f%n", nombre, getClass().getSimpleName(), calcularPago());
    }
}

class EmpleadoTiempoCompleto extends Empleado {
    private double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, double salarioMensual) {
        super(nombre);
        if (salarioMensual < 0) {
            throw new IllegalArgumentException("El salario mensual no puede ser negativo.");
        }
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularPago() {
        return salarioMensual;
    }
}

class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double pagoPorHora) {
        super(nombre);
        if (horasTrabajadas < 0 || pagoPorHora < 0) {
            throw new IllegalArgumentException("Las horas trabajadas y el pago por hora no pueden ser negativos.");
        }
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }
}

public class Ejercicio15 {
    public static void main(String[] args) {
        Empleado[] empleados = {
            new EmpleadoTiempoCompleto("Ana Lopez", 8000.00),
            new EmpleadoPorHoras("Carlos Perez", 90, 45.50)
        };

        for (Empleado empleado : empleados) {
            empleado.mostrarPago();
        }

        try {
            new EmpleadoPorHoras("Invalido", -5, 20.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear empleado: " + e.getMessage());
        }
    }
}
