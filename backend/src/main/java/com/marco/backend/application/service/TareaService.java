package com.marco.backend.application.service;

import com.marco.backend.domain.model.Tarea;
import com.marco.backend.domain.port.TareaRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TareaService {

    private final TareaRepositoryPort tareaRepositoryPort;

    public TareaService(TareaRepositoryPort tareaRepositoryPort) {
        this.tareaRepositoryPort = tareaRepositoryPort;
    }

    public Tarea crearTarea(Tarea tarea) {
        Tarea nuevaTarea = new Tarea(
                null,
                tarea.getTitulo(),
                tarea.getDescripcion(),
                false,
                LocalDateTime.now()
        );

        nuevaTarea.validarTitulo();

        return tareaRepositoryPort.guardar(nuevaTarea);
    }

    public List<Tarea> listarTareas() {
        return tareaRepositoryPort.listarTodas();
    }

    public Tarea completarTarea(Long id) {
        Tarea tarea = tareaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        tarea.completar();

        return tareaRepositoryPort.guardar(tarea);
    }

    public void eliminarTarea(Long id) {
        tareaRepositoryPort.eliminar(id);
    }
}