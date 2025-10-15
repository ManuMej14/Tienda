package org.uniquindio.edu.co.poo.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Factura {private String numero;
    private Date fecha;
    private Cliente cliente;
    private List<Producto> productos;

    public Factura(String numero, Cliente cliente) {
        this.numero = numero;
        this.fecha = new Date();
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecioUnitario();
        }
        double descuento = total * cliente.obtenerDescuento();
        return total - descuento;
    }

    public void mostrarFactura() {
        System.out.println("===== FACTURA =====");
        System.out.println("Número: " + numero);
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println(" - " + p.getNombre() + " ($" + p.getPrecioUnitario() + ")");
        }
        System.out.println("Total a pagar: $" + calcularTotal());
        System.out.println("====================\n");
    }
}