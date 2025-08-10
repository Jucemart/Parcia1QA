package repositories;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: PerroRepository.java
 * Descripción: Repositorio en memoria para perros.
 */

import entities.PerroEntity;
import entities.interfaces.ConsultarInterface;
import entities.interfaces.RegistrarInterface;

import java.util.*;

/**
 * NOTA: Repositorio en memoria.
 * Para producción se cambiaría List por una fuente persistente (DB).
 */
public class PerroRepository implements RegistrarInterface<PerroEntity>, ConsultarInterface<PerroEntity> {

    private final List<PerroEntity> data = new ArrayList<>();

    @Override
    public void registrar(PerroEntity entidad) {
        data.add(entidad); // OJO: no valida duplicados, se podría ampliar.
    }

    @Override
    public Optional<PerroEntity> consultarPorId(int id) {
        return data.stream().filter(p -> p.getId() == id).findFirst();
    }

    @Override
    public List<PerroEntity> consultarTodos() {
        return Collections.unmodifiableList(data);
    }
}
