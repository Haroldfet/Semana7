package org.example.biblioteca;

/**
 * Clase base para materiales de biblioteca
 */
public abstract class MaterialBiblioteca {
    private String titulo;
    private String autor;
    private int año;

    // Constructor sin parámetros
    public MaterialBiblioteca() {
    }

    // Constructor con parámetros
    public MaterialBiblioteca(String titulo, String autor, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAño() {
        return año;
    }

    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAño(int año) {
        this.año = año;
    }

    // Método que muestra información básica
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + año);
    }
}
