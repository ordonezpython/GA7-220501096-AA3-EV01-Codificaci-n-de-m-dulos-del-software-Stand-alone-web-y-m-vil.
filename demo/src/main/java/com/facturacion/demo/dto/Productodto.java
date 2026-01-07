package com.facturacion.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Productodto {
    private long Id_producto;
    private long Id_proveedor;
    private String nombre;
    private Integer precio;
    private String stock;
}
