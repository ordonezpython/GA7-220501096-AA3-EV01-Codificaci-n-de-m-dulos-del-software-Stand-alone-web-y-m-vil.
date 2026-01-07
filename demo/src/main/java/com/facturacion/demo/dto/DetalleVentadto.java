package com.facturacion.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class DetalleVentadto {
    private long Id;
    private long Id_venta;
    private long Id_producto;
    private Double cantidad;
    private Double subtotal;
}
