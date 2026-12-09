package com.salon.reservas.repository;

import com.salon.reservas.entity.HorarioSalon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioSalonRepository extends JpaRepository<HorarioSalon, Long> {
}
