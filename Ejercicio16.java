// Ejercicio 16: Sistema de Productos

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarInformacion() {
        System.out.printf("Producto: %s - Precio: Q%.2f%n", nombre, precio);
    }
}

class ProductoFisico extends Producto {
    private double peso;

    public ProductoFisico(String nombre, double precio, double peso) {
        super(nombre, precio);
        this.peso = peso;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Fisico, Peso: " + peso + " kg, Requiere envio.");
    }
}

class ProductoDigital extends Producto {
    private double tamanoMB;

    public ProductoDigital(String nombre, double precio, double tamanoMB) {
        super(nombre, precio);
        this.tamanoMB = tamanoMB;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Digital, Tamano: " + tamanoMB + " MB, Descarga inmediata.");
    }
}

public class Ejercicio16 {
    public static void main(String[] args) {
        Producto[] productos = {
            new ProductoFisico("Laptop", 6500.00, 2.3),
            new ProductoDigital("Curso de Java", 250.00, 850.5)
        };

        for (Producto producto : productos) {
            producto.mostrarInformacion();
            System.out.println("------------------------");
        }
    }
}
