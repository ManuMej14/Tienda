package org.uniquindio.edu.co.poo.model;

public class ClienteCorporativo extends Cliente {
    private String nit;
    private double descuentoNegociado;

    public ClienteCorporativo(String nombre, String cedula, String direccion, String nit, double descuentoNegociado) {
        super(nombre, cedula, direccion);
        this.nit = nit;
        this.descuentoNegociado = descuentoNegociado;
    }

    @Override
    public double obtenerDescuento() {
        return descuentoNegociado; // descuento definido para la empresa
    }
}