package com.marco.backend.infrastructure.repository;

import com.marco.backend.infrastructure.entity.TareaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTareaRepository extends JpaRepository<TareaEntity, Long> {
}
