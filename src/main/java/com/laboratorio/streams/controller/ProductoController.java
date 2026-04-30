package com.laboratorio.streams.controller;

import com.laboratorio.streams.model.Producto;
import com.laboratorio.streams.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Endpoint 1: Productos Válidos
    @GetMapping("/validos")
    public List<Producto> obtenerValidos() {
        return service.obtenerProductosValidos();
    }

    // Endpoint 2: Descuento a Tecnología
    @GetMapping("/descuento")
    public List<Producto> aplicarDescuento(
            @RequestParam(defaultValue = "15.0") double porcentaje) {
        return service.aplicarDescuentoTecnologia(porcentaje);
    }

    // Endpoint 3: Catálogo Agrupado
    @GetMapping("/catalogo")
    public Map<String, List<String>> obtenerCatalogo() {
        return service.generarCatalogoAgrupado();
    }
}