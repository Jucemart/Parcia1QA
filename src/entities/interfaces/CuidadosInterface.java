package entities.interfaces;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: CuidadosInterface.java
 * Descripción: Contrato de comportamiento específico de atención animal.
 */

public interface CuidadosInterface {
    String fichaBasica();           // Resumen visible en pantalla/impresión
    double calcularDosis(double kg); // Dosis estándar por kilogramo (ejemplo)
}
