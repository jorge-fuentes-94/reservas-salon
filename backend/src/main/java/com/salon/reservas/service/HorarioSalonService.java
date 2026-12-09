package com.salon.reservas.service;

import com.salon.reservas.entity.HorarioSalon;
import com.salon.reservas.repository.HorarioSalonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HorarioSalonService {

    private final HorarioSalonRepository repository;
    private final SalonService salonService;

    public List<HorarioSalon> listar() {
        return repository.findAll();
    }

    public HorarioSalon buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Horario no encontrado"));
    }

    public HorarioSalon crear(HorarioSalon horario) {
        horario.setId(null);
        horario.setSalon(salonService.delCuerpo(horario.getSalon()));
        return repository.save(horario);
    }

    public HorarioSalon actualizar(Long id, HorarioSalon horario) {
        buscar(id);
        horario.setId(id);
        horario.setSalon(salonService.delCuerpo(horario.getSalon()));
        return repository.save(horario);
    }

    public void borrar(Long id) {
        repository.delete(buscar(id));
    }
}
