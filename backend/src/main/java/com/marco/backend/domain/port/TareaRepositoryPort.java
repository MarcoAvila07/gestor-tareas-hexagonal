package com.marco.backend.domain.port;

import com.marco.backend.domain.model.Tarea;

import java.util.List;
import java.util.Optional;

public interface TareaRepositoryPort {

    Tarea guardar(Tarea tarea);

    List<Tarea> listarTodas();

    Optional<Tarea> buscarPorId(Long id);

    void eliminar(Long id);
}
