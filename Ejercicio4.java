// Ejercicio 4: Sistema de Biblioteca

abstract class Material {
    protected String titulo;
    protected String autor;

    public Material(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public abstract void mostrarInformacion();
}

class Libro extends Material {
    private int numeroPaginas;

    public Libro(String titulo, String autor, int numeroPaginas) {
        super(titulo, autor);
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Paginas: " + numeroPaginas);
    }
}

class Revista extends Material {
    private int numeroEdicion;

    public Revista(String titulo, String autor, int numeroEdicion) {
        super(titulo, autor);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Revista: " + titulo + " | Autor: " + autor + " | Edicion: " + numeroEdicion);
    }
}

public class Ejercicio4 {
    public static void main(String[] args) {
        Material[] materiales = {
            new Libro("Cien Anios de Soledad", "Gabriel Garcia Marquez", 471),
            new Revista("National Geographic", "Varios Autores", 245)
        };

        for (Material material : materiales) {
            material.mostrarInformacion();
        }
    }
}
