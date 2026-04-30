package com.laboratorio.streams.util;

import com.laboratorio.streams.model.Producto;

@FunctionalInterface
public interface FormateadorProducto {
    String formatear(Producto producto);

    static FormateadorProducto resumen() {
        return p -> "[" + p.getCategoria() + "] " + p.getNombre() +
                " $" + p.getPrecio() + " (" + p.getStock() + " unidades)";
    }

    static FormateadorProducto etiqueta() {
        return p -> "SKU-" + p.getId() + ": " + p.getNombre() +
                " | " + p.getCategoria();
    }
}
