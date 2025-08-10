package repositories;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: GatoRepository.java
 * Descripción: Repositorio en memoria para gatos.
 */

import entities.GatoEntity;
import entities.interfaces.ConsultarInterface;
import entities.interfaces.RegistrarInterface;

import java.util.*;

public class GatoRepository implements RegistrarInterface<GatoEntity>, ConsultarInterface<GatoEntity> {

    private final List<GatoEntity> data = new ArrayList<>();

    @Override
    public void registrar(GatoEntity entidad) {
        data.add(entidad);
    }

    @Override
    public Optional<GatoEntity> consultarPorId(int id) {
        return data.stream().filter(g -> g.getId() == id).findFirst();
    }

    @Override
    public List<GatoEntity> consultarTodos() {
        return Collections.unmodifiableList(data);
    }
}
