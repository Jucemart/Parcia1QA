package entities;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: AnimalEntity.java
 * Descripción: Clase base abstracta para todos los animales.
 */
import java.util.Objects;

public abstract class AnimalEntity {
    protected int id;
    protected String nombre;
    protected double pesoKg;

    protected AnimalEntity(int id, String nombre, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.pesoKg = pesoKg;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPesoKg() { return pesoKg; }

    /** Cada subclase define su especie (PERRO, GATO, etc.) */
    public abstract String getEspecie();

    /** Identidad corta reutilizable en listados y logs. */
    public String identidad() {
        return "[" + getEspecie() + "] " + id + " - " + nombre + " (" + pesoKg + " kg)";
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnimalEntity)) return false;
        AnimalEntity that = (AnimalEntity) o;
        return id == that.id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
