package com.salon.reservas.controller;

import com.salon.reservas.entity.HorarioSalon;
import com.salon.reservas.service.HorarioSalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/horarios-salon")
@RequiredArgsConstructor
public class HorarioSalonController {

    private final HorarioSalonService service;

    @GetMapping
    public List<HorarioSalon> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public HorarioSalon buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HorarioSalon crear(@RequestBody HorarioSalon horario) {
        return service.crear(horario);
    }

    @PutMapping("/{id}")
    public HorarioSalon actualizar(@PathVariable Long id, @RequestBody HorarioSalon horario) {
        return service.actualizar(id, horario);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}
