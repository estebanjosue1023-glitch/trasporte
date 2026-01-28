
package com.example.seguimiento.controller;

import com.example.seguimiento.entity.Incidencia;
import com.example.seguimiento.service.IncidenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    private final IncidenciaService service;

    public IncidenciaController(IncidenciaService service) {
        this.service = service;
    }

    @PostMapping
    public Incidencia registrar(@RequestBody Incidencia incidencia) {
        return service.registrar(incidencia);
    }

    @GetMapping
    public List<Incidencia> listar() {
        return service.listar();
    }
}
