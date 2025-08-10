/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: Main.java
 * Descripción: Punto de entrada. Demuestra uso de la clase abstracta + interfaces
 *              y el flujo Repositorios/Servicios.
 */

import entities.GatoEntity;
import entities.PerroEntity;
import repositories.GatoRepository;
import repositories.PerroRepository;
import services.GatoService;
import services.PerroService;

public class Main {
    public static void main(String[] args) {
        // Inyección manual simple (sin framework)
        PerroService perroService = new PerroService(new PerroRepository());
        GatoService gatoService   = new GatoService(new GatoRepository());

        // Altas
        perroService.registrarPerro(1, "Toby", 12.5, "Labrador");
        perroService.registrarPerro(2, "Nina", 7.8, "Beagle");
        gatoService.registrarGato(10, "Mishi", 4.2, true);
        gatoService.registrarGato(11, "Tigre", 5.0, false);

        // Listado + uso de interfaz de cuidados (ficha + dosis)
        System.out.println("== PERROS ==");
        for (PerroEntity p : perroService.listar()) {
            System.out.println(p.fichaBasica() + " | Dosis: " + String.format("%.2f", p.calcularDosis(2.0)) + " mg");
        }

        System.out.println("\n== GATOS ==");
        for (GatoEntity g : gatoService.listar()) {
            System.out.println(g.fichaBasica() + " | Dosis: " + String.format("%.2f", g.calcularDosis(2.0)) + " mg");
        }
    }
}
