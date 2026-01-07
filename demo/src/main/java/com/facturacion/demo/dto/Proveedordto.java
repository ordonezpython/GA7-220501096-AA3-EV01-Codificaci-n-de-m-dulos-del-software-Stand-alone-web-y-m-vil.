package com.facturacion.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Proveedordto {
    private long Id;
    private String nombre;
    private String direccion;
    private long contacto;
}
