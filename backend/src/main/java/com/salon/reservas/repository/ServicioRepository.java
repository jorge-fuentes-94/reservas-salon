package com.salon.reservas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.salon.reservas.entity.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {

    List<Servicio> findByActivoTrue();
    List<Servicio> findByCategoria(String categoria);

}
