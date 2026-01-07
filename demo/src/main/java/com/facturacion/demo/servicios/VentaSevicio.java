package com.facturacion.demo.servicios;

import com.facturacion.demo.entity.Ventaentity;
import com.facturacion.demo.repositorios.VentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VentaSevicio {

    @Autowired
    private VentaRepositorio ventaRepositorio;

    public List<Ventaentity> listarventas() {
        return ventaRepositorio.findAll();
    }

    public Optional<Ventaentity> listarventa(Long id) {
        return ventaRepositorio.findById(id);
    }

    public Ventaentity crearventa(Ventaentity ventaentity) {
        return ventaRepositorio.save(ventaentity);
    }

    public Ventaentity editarventa(Long ventaid, Ventaentity ventaentity) {
        return ventaRepositorio.save(ventaentity);
    }

    public void eliminarventa(Long id) {
        ventaRepositorio.deleteById(id);
    }

}
