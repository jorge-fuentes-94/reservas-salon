package com.salon.reservas.service;

import com.salon.reservas.entity.Salon;
import com.salon.reservas.repository.SalonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonService {

    private final SalonRepository repository;

    public List<Salon> listar() {
        return repository.findAll();
    }

    public Salon buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Salón no encontrado"));
    }

    public Salon crear(Salon salon) {
        // La aplicación gestiona un único salón.
        if (repository.count() > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El salón ya existe; modifícalo con PUT");
        }
        salon.setId(null);
        return repository.save(salon);
    }

    public Salon actualizar(Long id, Salon salon) {
        buscar(id);
        salon.setId(id);
        return repository.save(salon);
    }

    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    // Para HorarioSalon y Festivo: sustituye el salón que llega en el JSON por el de la BD.
    public Salon delCuerpo(Salon salon) {
        if (salon == null || salon.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Falta el salón: {\"salon\": {\"id\": 1}}");
        }
        return buscar(salon.getId());
    }
}
