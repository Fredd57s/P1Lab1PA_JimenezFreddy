package com.laboratorio.streams.service;

import com.laboratorio.streams.model.Producto;
import com.laboratorio.streams.repository.ProductoRepository;
import com.laboratorio.streams.util.FormateadorProducto;
import com.laboratorio.streams.util.TransformadorProducto;
import com.laboratorio.streams.util.ValidadorProducto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> obtenerProductosValidos() {
        // Obtener el validador combinado
        ValidadorProducto validador = ValidadorProducto.precioPositivo()
                .and(ValidadorProducto.activo());

        // Obtener todos los productos, convertir a Stream, filtrar y recolectar
        return repository.findAll().stream()
                .filter(producto -> validador.validar(producto))
                .collect(Collectors.toList());
    }

    public List<Producto> aplicarDescuentoTecnologia(double porcentaje) {
        // Obtener función de transformación configurada con el porcentaje
        TransformadorProducto descuento = TransformadorProducto.aplicarDescuento(porcentaje);

        // Procesar el Stream: filtro, transformación y recolección
        return repository.findAll().stream()
                .filter(producto -> producto.getCategoria().equals("Tecnología"))
                .map(producto -> descuento.transformar(producto))
                .collect(Collectors.toList());
    }

    public java.util.Map<String, List<String>> generarCatalogoAgrupado() {
        // Obtener formateador
        FormateadorProducto formateador = FormateadorProducto.resumen();

        // Procesar el Stream
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.mapping(
                                producto -> formateador.formatear(producto),
                                Collectors.toList()
                        )
                ));
    }
}