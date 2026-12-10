package com.salon.reservas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.salon.reservas.entity.TramoServicio;

public interface TramoServicioRepository extends JpaRepository<TramoServicio, Long> {
    
    List<TramoServicio> findByServicioIdOrderByOrdenAsc(Long servicioId);
    void deleteByServicioId(Long servicioId);



}
