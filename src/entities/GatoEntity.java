package entities;
/*
 * Autor: Julio Martinez <jmartinez45@miumg.edu.gt>
 * Proyecto: Veterinaria - Gestión de Animales
 * Archivo: GatoEntity.java
 * Descripción: Entidad concreta de gatos.
 */

import entities.interfaces.CuidadosInterface;
public class GatoEntity extends AnimalEntity implements CuidadosInterface {
    private boolean esIndoor;

    public GatoEntity(int id, String nombre, double pesoKg, boolean esIndoor) {
        super(id, nombre, pesoKg);
        this.esIndoor = esIndoor;
    }

    public boolean isIndoor() { return esIndoor; }

    @Override public String getEspecie() { return "GATO"; }

    @Override
    public String fichaBasica() {
        return identidad() + " | Ambiente: " + (esIndoor ? "Interior" : "Exterior");
    }

    @Override
    public double calcularDosis(double mgPorKg) {
        // En gatos, ajustar 0.8x mg/kg (ejemplo prudente)
        return this.pesoKg * mgPorKg * 0.8;
    }
}
