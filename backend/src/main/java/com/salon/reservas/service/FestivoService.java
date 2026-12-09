package com.salon.reservas.service;

import com.salon.reservas.entity.Festivo;
import com.salon.reservas.repository.FestivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FestivoService {

    private final FestivoRepository repository;
    private final SalonService salonService;

    public List<Festivo> listar() {
        return repository.findAll();
    }

    public Festivo buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Festivo no encontrado"));
    }

    public Festivo crear(Festivo festivo) {
        festivo.setId(null);
        festivo.setSalon(salonService.delCuerpo(festivo.getSalon()));
        return repository.save(festivo);
    }

    public Festivo actualizar(Long id, Festivo festivo) {
        buscar(id);
        festivo.setId(id);
        festivo.setSalon(salonService.delCuerpo(festivo.getSalon()));
        return repository.save(festivo);
    }

    public void borrar(Long id) {
        repository.delete(buscar(id));
    }
}
