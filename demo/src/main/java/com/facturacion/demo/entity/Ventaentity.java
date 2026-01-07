package com.facturacion.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_venta")
public class Ventaentity {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta",unique = true,nullable = false)
    private long id;
    @Column(name = "fecha_venta")
    private LocalDate fecha;
    @Column (name = "id_cliente", nullable = false)
    private long idCliente;
    @Column (name = "id_empleado", nullable = false)
    private long idEmpleado;

}
