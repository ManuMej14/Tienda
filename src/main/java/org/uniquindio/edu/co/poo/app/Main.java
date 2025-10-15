package org.uniquindio.edu.co.poo.app;

import org.uniquindio.edu.co.poo.model.*;

public class Main {
    public static void main(String[] args) {
        // Registrar clientes
        ClienteFrecuente cf = new ClienteFrecuente("Ana López", "12345", "Calle 10 #4-50", 120);
        ClienteCorporativo cc = new ClienteCorporativo("Empresa ABC", "98765", "Av. Principal #100", "900456789-1", 0.10);

        // Registrar productos
        Producto p1 = new ProductoAlimenticio("A001", "Pan integral", 3500, "2025-12-01");
        Producto p2 = new ProductoElectrodomestico("E001", "Licuadora", 180000, 24);
        Producto p3 = new ProductoAlimenticio("A002", "Leche entera", 4200, "2025-06-10");

        // Generar factura para cliente frecuente
        Factura factura1 = new Factura("F001", cf);
        factura1.agregarProducto(p1);
        factura1.agregarProducto(p3);
        factura1.mostrarFactura();

        // Generar factura para cliente corporativo
        Factura factura2 = new Factura("F002", cc);
        factura2.agregarProducto(p2);
        factura2.mostrarFactura();
    }
}