package com.santiago.inventario.controller;

import com.santiago.inventario.dto.ProductoRequest;
import com.santiago.inventario.dto.ProductoResponse;
import com.santiago.inventario.mapper.ProductoMapper;
import com.santiago.inventario.model.Producto;
import com.santiago.inventario.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> registrar(
            @Valid @RequestBody ProductoRequest request) {

        Producto producto = ProductoMapper.toEntity(request);
        Producto registrado = productoService.registrar(producto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProductoMapper.toResponse(registrado));
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {

        List<ProductoResponse> productos = productoService.listar()
                .stream()
                .map(ProductoMapper::toResponse)
                .toList();

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> buscarPorId(
            @PathVariable Long id) {

        Producto producto = productoService.buscarPorId(id);

        return ResponseEntity.ok(ProductoMapper.toResponse(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequest request) {

        Producto datos = ProductoMapper.toEntity(request);
        Producto actualizado = productoService.actualizar(id, datos);

        return ResponseEntity.ok(ProductoMapper.toResponse(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        productoService.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoResponse>> buscar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String categoria) {

        List<Producto> resultados;

        if (nombre != null && !nombre.isBlank()) {
            resultados = productoService.buscarPorNombre(nombre);
        } else if (categoria != null && !categoria.isBlank()) {
            resultados = productoService.buscarPorCategoria(categoria);
        } else {
            return ResponseEntity.badRequest().build();
        }

        List<ProductoResponse> respuesta = resultados.stream()
                .map(ProductoMapper::toResponse)
                .toList();

        return ResponseEntity.ok(respuesta);
    }
}