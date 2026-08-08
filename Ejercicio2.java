// Ejercicio 2: Sistema de Vehiculos

class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Anio: " + anio);
    }
}

class Carro extends Vehiculo {
    private int numeroPuertas;

    public Carro(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Carro, Numero de puertas: " + numeroPuertas);
    }
}

class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String marca, String modelo, int anio, boolean tieneSidecar) {
        super(marca, modelo, anio);
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Moto, Tiene sidecar: " + tieneSidecar);
    }
}

public class Ejercicio2 {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Carro("Toyota", "Corolla", 2022, 4),
            new Moto("Honda", "CBR600", 2021, false)
        };

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.mostrarDatos();
            System.out.println("------------------------");
        }
    }
}
