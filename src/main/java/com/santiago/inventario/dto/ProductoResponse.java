package com.santiago.inventario.dto;

import java.math.BigDecimal;

public record ProductoResponse(
        Long id,
        String nombre,
        String descripcion,
        String categoria,
        BigDecimal precio,
        Integer stock
) {}
