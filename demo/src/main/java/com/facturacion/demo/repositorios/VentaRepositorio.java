package com.facturacion.demo.repositorios;

import com.facturacion.demo.entity.Ventaentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepositorio extends JpaRepository<Ventaentity, Long> {
}

