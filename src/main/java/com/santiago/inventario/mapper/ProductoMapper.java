package com.santiago.inventario.mapper;

import com.santiago.inventario.dto.ProductoRequest;
import com.santiago.inventario.dto.ProductoResponse;
import com.santiago.inventario.model.Producto;

public final class ProductoMapper {

    private ProductoMapper() {
    }

    public static Producto toEntity(ProductoRequest request) {
        return new Producto(
                request.nombre(),
                request.descripcion(),
                request.categoria(),
                request.precio(),
                request.stock()
        );
    }

    public static ProductoResponse toResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStock()
        );
    }
}
