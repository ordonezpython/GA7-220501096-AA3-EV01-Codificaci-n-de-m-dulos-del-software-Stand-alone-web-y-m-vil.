package com.facturacion.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Ventadto {
    private long id;
    private LocalDate fecha;
    private long idCliente;
    private long idEmpleado;

    private Double total;

    private Long idDetalleVenta;


    private List<VentaProductodto> detalle;
}
