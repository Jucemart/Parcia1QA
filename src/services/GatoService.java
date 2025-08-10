package services;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: GatoService.java
 * Descripción: Lógica de negocio para gatos (usa GatoRepository).
 */

import entities.GatoEntity;
import repositories.GatoRepository;

import java.util.List;
import java.util.Optional;

public class GatoService {
    private final GatoRepository repo;

    public GatoService(GatoRepository repo) {
        this.repo = repo;
    }

    public void registrarGato(int id, String nombre, double pesoKg, boolean esIndoor) {
        if (pesoKg <= 0) throw new IllegalArgumentException("El peso debe ser positivo.");
        repo.registrar(new GatoEntity(id, nombre, pesoKg, esIndoor));
    }

    public Optional<GatoEntity> buscarPorId(int id) {
        return repo.consultarPorId(id);
    }

    public List<GatoEntity> listar() {
        return repo.consultarTodos();
    }
}
