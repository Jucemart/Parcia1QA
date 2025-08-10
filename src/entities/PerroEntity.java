package entities;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: PerroEntity.java
 * Descripción: Entidad concreta de perros.
 */
import entities.interfaces.CuidadosInterface;
public class PerroEntity extends AnimalEntity implements CuidadosInterface {
    private String raza;

    public PerroEntity(int id, String nombre, double pesoKg, String raza) {
        super(id, nombre, pesoKg);
        this.raza = raza;
    }

    public String getRaza() { return raza; }

    @Override public String getEspecie() { return "PERRO"; }

    @Override
    public String fichaBasica() {
        return identidad() + " | Raza: " + raza;
    }

    @Override
    public double calcularDosis(double mgPorKg) {
        // En perros, aplicar 1.0x mg/kg (ejemplo)
        return this.pesoKg * mgPorKg;
    }
}
