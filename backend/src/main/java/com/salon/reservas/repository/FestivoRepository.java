package com.salon.reservas.repository;

import com.salon.reservas.entity.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FestivoRepository extends JpaRepository<Festivo, Long> {
}
