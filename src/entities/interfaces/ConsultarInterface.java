package entities.interfaces;

/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: ConsultarInterface.java
 * Descripción: Operaciones de consulta genéricas para repositorios.
 */

import java.util.*;

public interface ConsultarInterface<T> {
    Optional<T> consultarPorId(int id);
    List<T> consultarTodos();
}
