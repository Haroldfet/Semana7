package org.example.biblioteca;

/**
 * Clase que representa una tesis en la biblioteca
 */
public class Tesis extends MaterialBiblioteca {
    private String universidad;

    // Constructor sin parámetros
    public Tesis() {
        super();
    }

    // Constructor con parámetros
    public Tesis(String titulo, String autor, int año, String universidad) {
        super(titulo, autor, año);
        this.universidad = universidad;
    }

    // Getter
    public String getUniversidad() {
        return universidad;
    }

    // Setter
    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    // Sobrescribe el método mostrarInfo para incluir la universidad
    @Override
    public void mostrarInfo() {
        System.out.println("=== TESIS ===");
        super.mostrarInfo();
        System.out.println("Universidad: " + universidad);
        System.out.println();
    }
}
