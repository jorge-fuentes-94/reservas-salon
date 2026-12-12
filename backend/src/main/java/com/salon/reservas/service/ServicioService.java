package com.salon.reservas.service;

import com.salon.reservas.entity.Servicio;
import com.salon.reservas.entity.TipoTramo;
import com.salon.reservas.entity.TramoServicio;
import com.salon.reservas.repository.ServicioRepository;
import com.salon.reservas.repository.TramoServicioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final TramoServicioRepository tramoServicioRepository;

    public ServicioService(ServicioRepository servicioRepository,TramoServicioRepository tramoServicioRepository) {
        this.servicioRepository = servicioRepository;
        this.tramoServicioRepository = tramoServicioRepository;
    }

    public List<Servicio> listarTodos() {
        return servicioRepository.findAll();
    }

    public List<Servicio> listarActivos() {
        return servicioRepository.findByActivoTrue();
    }

    public Servicio buscarPorId(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Servicio no encontrado con id: " + id));
    }


    public Servicio crear(Servicio servicio) {
        if (servicio.getActivo() == null) {
            servicio.setActivo(true);
        }
        return servicioRepository.save(servicio);
    }


    public Servicio actualizar(Long id, Servicio datosActualizados) {
        Servicio existente = buscarPorId(id);

        existente.setCategoria(datosActualizados.getCategoria());
        existente.setNombre(datosActualizados.getNombre());
        existente.setPrecio(datosActualizados.getPrecio());
        if (datosActualizados.getActivo() != null) {
            existente.setActivo(datosActualizados.getActivo());
        }

        return servicioRepository.save(existente);
    }


    @Transactional
    public void eliminar(Long id) {
        Servicio existente = buscarPorId(id);
        tramoServicioRepository.deleteByServicioId(id);
        servicioRepository.delete(existente);
    }

  
    public List<TramoServicio> obtenerTramos(Long servicioId) {
        buscarPorId(servicioId);
        return tramoServicioRepository.findByServicioIdOrderByOrdenAsc(servicioId);
    }


    @Transactional
    public List<TramoServicio> guardarTramos(Long servicioId, List<TramoServicio> tramos) {
        Servicio servicio = buscarPorId(servicioId);

        if (tramos == null || tramos.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El servicio debe tener al menos un tramo");
        }


        tramoServicioRepository.deleteByServicioId(servicioId);

        int ordenSecuencial = 1;
        for (TramoServicio tramo : tramos) {
            if (tramo.getMinutos() == null || tramo.getMinutos() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Los minutos del tramo deben ser mayores que 0");
            }
            if (tramo.getTipo() == null) {
                tramo.setTipo(TipoTramo.ACTIVO);
            }
            tramo.setId(null);
            tramo.setServicio(servicio);
            tramo.setOrden(ordenSecuencial++);
            tramoServicioRepository.save(tramo);
        }

        return tramoServicioRepository.findByServicioIdOrderByOrdenAsc(servicioId);
    }
}