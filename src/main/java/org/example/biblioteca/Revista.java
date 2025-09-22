package org.example.biblioteca;

/**
 * Clase que representa una revista en la biblioteca
 */
public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;

    // Constructor sin parámetros
    public Revista() {
        super();
    }

    // Constructor con parámetros
    public Revista(String titulo, String autor, int año, int numeroEdicion) {
        super(titulo, autor, año);
        this.numeroEdicion = numeroEdicion;
    }

    // Getter
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    // Setter
    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    // Sobrescribe el método mostrarInfo para incluir el número de edición
    @Override
    public void mostrarInfo() {
        System.out.println("=== REVISTA ===");
        super.mostrarInfo();
        System.out.println("Número de Edición: " + numeroEdicion);
        System.out.println();
    }
}
