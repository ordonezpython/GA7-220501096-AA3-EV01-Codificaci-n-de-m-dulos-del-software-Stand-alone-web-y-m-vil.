package com.facturacion.demo.dto;

import com.facturacion.demo.modelo.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor

public class VentaProductodto {
    private Long Id;
    private Venta venta;
    private Producto producto;
    private double precio;
    private String stock;
    private String nombre;
}
