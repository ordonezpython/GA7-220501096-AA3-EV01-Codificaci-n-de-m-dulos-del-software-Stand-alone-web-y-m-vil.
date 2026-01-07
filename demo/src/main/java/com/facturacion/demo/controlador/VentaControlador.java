package com.facturacion.demo.controlador;

import com.facturacion.demo.entity.Ventaentity;
import com.facturacion.demo.servicios.VentaSevicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/ventas")
public class VentaControlador {

    @Autowired
    private VentaSevicio ventaSevicio;

    @PostMapping
    public Ventaentity crearVenta(@RequestBody Ventaentity ventaentity) {
        return ventaSevicio.crearventa(ventaentity);
    }

    @GetMapping
    public List<Ventaentity> listarVentas() {
        return ventaSevicio.listarventas();
    }

    @GetMapping("/{ventaid}")
    public Optional<Ventaentity> listarventa(@PathVariable Long ventaid) {
        return ventaSevicio.listarventa(ventaid);
    }

    @PutMapping("/{ventaid}")
    public Ventaentity editarventa(@PathVariable Long ventaid, @RequestBody Ventaentity ventaentity) {
        return ventaSevicio.editarventa(ventaid, ventaentity);
    }

    @DeleteMapping("/{ventaid}")
    public void eliminarventa(@PathVariable Long ventaid) {
        ventaSevicio.eliminarventa(ventaid);
    }
}
