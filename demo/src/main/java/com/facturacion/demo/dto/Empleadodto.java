package com.facturacion.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Empleadodto {
    private long Id;
    private String nombre;
    private Double salario;
    private String cargo;
}
