package com.marco.backend.infrastructure.repository;

import com.marco.backend.domain.model.Tarea;
import com.marco.backend.domain.port.TareaRepositoryPort;
import com.marco.backend.infrastructure.entity.TareaEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TareaRepositoryAdapter implements TareaRepositoryPort {

    private final JpaTareaRepository jpaTareaRepository;

    public TareaRepositoryAdapter(JpaTareaRepository jpaTareaRepository) {
        this.jpaTareaRepository = jpaTareaRepository;
    }

    @Override
    public Tarea guardar(Tarea tarea) {
        TareaEntity entity = convertirAEntity(tarea);
        TareaEntity tareaGuardada = jpaTareaRepository.save(entity);
        return convertirADominio(tareaGuardada);
    }

    @Override
    public List<Tarea> listarTodas() {
        return jpaTareaRepository.findAll()
                .stream()
                .map(this::convertirADominio)
                .toList();
    }

    @Override
    public Optional<Tarea> buscarPorId(Long id) {
        return jpaTareaRepository.findById(id)
                .map(this::convertirADominio);
    }

    @Override
    public void eliminar(Long id) {
        jpaTareaRepository.deleteById(id);
    }

    private TareaEntity convertirAEntity(Tarea tarea) {
        return new TareaEntity(
                tarea.getId(),
                tarea.getTitulo(),
                tarea.getDescripcion(),
                tarea.isCompletada(),
                tarea.getFechaCreacion()
        );
    }

    private Tarea convertirADominio(TareaEntity entity) {
        return new Tarea(
                entity.getId(),
                entity.getTitulo(),
                entity.getDescripcion(),
                entity.isCompletada(),
                entity.getFechaCreacion()
        );
    }
}