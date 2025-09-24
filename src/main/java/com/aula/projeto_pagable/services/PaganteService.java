package com.aula.projeto_pagable.services;

import com.aula.projeto_pagable.dtos.PaganteDTO;

import java.util.List;

public interface PaganteService {
    PaganteDTO criar(PaganteDTO dto);
    PaganteDTO atualizar1(Long id, PaganteDTO dto);
    PaganteDTO buscarPorId(Long id);
    List<PaganteDTO> listarTodos();
    void deletar(Long id);

}
