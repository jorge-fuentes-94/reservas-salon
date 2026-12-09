package com.salon.reservas.controller;

import com.salon.reservas.entity.Festivo;
import com.salon.reservas.service.FestivoService;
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
@RequestMapping("/api/festivos")
@RequiredArgsConstructor
public class FestivoController {

    private final FestivoService service;

    @GetMapping
    public List<Festivo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Festivo buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Festivo crear(@RequestBody Festivo festivo) {
        return service.crear(festivo);
    }

    @PutMapping("/{id}")
    public Festivo actualizar(@PathVariable Long id, @RequestBody Festivo festivo) {
        return service.actualizar(id, festivo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}
