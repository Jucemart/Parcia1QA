package entities.interfaces;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: RegistrarInterface.java
 * Descripción: Operaciones de registro/alta para repositorios.
 */

public interface RegistrarInterface<T> {
    void registrar(T entidad);
}
