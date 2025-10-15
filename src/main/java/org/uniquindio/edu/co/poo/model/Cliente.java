package org.uniquindio.edu.co.poo.model;

public abstract class Cliente {
    protected String nombre;
    protected String cedula;
    protected String direccion;

    public Cliente(String nombre, String cedula, String direccion) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
    }

    public double obtenerDescuento() {
        return 0.0; // Sin descuento por defecto
    }

    public String getNombre() {
        return nombre;
    }
}

