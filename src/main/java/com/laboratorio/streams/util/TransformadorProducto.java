package com.laboratorio.streams.util;

import com.laboratorio.streams.model.Producto;

@FunctionalInterface
public interface TransformadorProducto {
    Producto transformar(Producto producto);

    static TransformadorProducto aplicarDescuento(double porcentaje) {
        return p -> {
            Producto modificado = new Producto(
                    p.getId(), p.getNombre(), p.getCategoria(),
                    p.getPrecio(), p.getStock(), p.getActivo()
            );

            double descuento = modificado.getPrecio() * (porcentaje / 100.0);
            modificado.setPrecio(modificado.getPrecio() - descuento);

            return modificado;
        };
    }

    static TransformadorProducto desactivar() {
        return p -> {
            Producto modificado = new Producto(
                    p.getId(), p.getNombre(), p.getCategoria(),
                    p.getPrecio(), p.getStock(), p.getActivo()
            );
            modificado.setActivo(false);
            return modificado;
        };
    }
}