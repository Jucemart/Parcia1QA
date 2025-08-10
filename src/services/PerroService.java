package services;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: PerroService.java
 * Descripción: Lógica de negocio para perros (usa PerroRepository).
 */

import entities.PerroEntity;
import repositories.PerroRepository;

import java.util.List;
import java.util.Optional;

/**
 * CAPA SERVICE:
 * - Valida/transforma datos antes de tocar el repositorio.
 * - Orquesta reglas de negocio (p. ej., evitar IDs duplicados, notificar, etc.).
 */
public class PerroService {
    private final PerroRepository repo;

    public PerroService(PerroRepository repo) {
        this.repo = repo;
    }

    public void registrarPerro(int id, String nombre, double pesoKg, String raza) {
        // Ejemplo de validación mínima
        if (pesoKg <= 0) throw new IllegalArgumentException("El peso debe ser positivo.");
        repo.registrar(new PerroEntity(id, nombre, pesoKg, raza));
    }

    public Optional<PerroEntity> buscarPorId(int id) {
        return repo.consultarPorId(id);
    }

    public List<PerroEntity> listar() {
        return repo.consultarTodos();
    }
}
