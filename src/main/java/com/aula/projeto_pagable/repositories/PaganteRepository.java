package com.aula.projeto_pagable.repositories;

import com.aula.projeto_pagable.models.Pagante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaganteRepository extends JpaRepository<Pagante, Long> {
    Optional<Pagante> findByEmail(String email);
    boolean existsByEmail(String email);
}
