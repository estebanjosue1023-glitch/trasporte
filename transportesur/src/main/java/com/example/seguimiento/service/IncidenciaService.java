
package com.example.seguimiento.service;

import com.example.seguimiento.entity.Incidencia;
import com.example.seguimiento.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    private final IncidenciaRepository repository;

    public IncidenciaService(IncidenciaRepository repository) {
        this.repository = repository;
    }

    public Incidencia registrar(Incidencia incidencia) {
        incidencia.setFechaHora(LocalDateTime.now());
        return repository.save(incidencia);
    }

    public List<Incidencia> listar() {
        return repository.findAll();
    }
}
