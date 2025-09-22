package org.example;

import org.example.biblioteca.*;

/**
 * Clase principal que demuestra el uso de polimorfismo con materiales de biblioteca
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA ===");
        System.out.println("Demostrando polimorfismo con materiales de biblioteca\n");

        // Crear un arreglo de tipo MaterialBiblioteca de tamaño 3
        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        // Guardar un Libro, una Revista y una Tesis en el arreglo
        materiales[0] = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo mágico");
        materiales[1] = new Revista("National Geographic", "Varios autores", 2023, 156);
        materiales[2] = new Tesis("Inteligencia Artificial en la Medicina", "Ana González", 2023, "Universidad Nacional");

        // Recorrer el arreglo e invocar el método mostrarInfo() en cada posición
        // Esto demuestra polimorfismo: el mismo método produce comportamientos diferentes
        System.out.println("Recorriendo el arreglo con polimorfismo:\n");
        for (int i = 0; i < materiales.length; i++) {
            System.out.println("Material " + (i + 1) + ":");
            materiales[i].mostrarInfo(); // Polimorfismo en acción
        }

        // Demostración adicional usando foreach
        System.out.println("--- Usando foreach ---\n");
        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
        }
    }
}
