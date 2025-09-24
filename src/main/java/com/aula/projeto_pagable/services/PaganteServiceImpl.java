package com.aula.projeto_pagable.services;

import com.aula.projeto_pagable.dtos.PaganteDTO;
import com.aula.projeto_pagable.excepetions.ResourceNotFoundException;
import com.aula.projeto_pagable.models.Pagante;
import com.aula.projeto_pagable.repositories.PaganteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaganteServiceImpl implements PaganteService{

    private final PaganteRepository repository;

    public PaganteServiceImpl(PaganteRepository repository) {
        this.repository = repository;
    }

    private PaganteDTO toDto(Pagante p){
        PaganteDTO dto = new PaganteDTO();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setEmail(p.getEmail());
        dto.setTelefone(p.getTelefone());
        dto.setDocumento(p.getDocumento());
        return dto;
    }

    private Pagante toEntity(PaganteDTO dto){
        Pagante p = new Pagante();
        p.setNome(dto.getNome());
        p.setEmail(dto.getEmail());
        p.setTelefone(dto.getTelefone());
        p.setDocumento(dto.getDocumento());
        return p;
    }

    @Override
    public PaganteDTO criar(PaganteDTO dto) {
        if(repository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("Email já cadastrado");
        }
        Pagante p =  toEntity(dto);
        Pagante salvo =  repository.save(p);
        return toDto(salvo);
    }

    @Override
    public PaganteDTO atualizar1(Long id, PaganteDTO dto) {
        return null;
    }

    @Transactional(readOnly = true)
    @Override
    public PaganteDTO buscarPorId(Long id) {
        Pagante p = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Pagante não encontrado"));
        return toDto(p);
    }

    @Transactional(readOnly = true)
    @Override
    public List<PaganteDTO> listarTodos() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void deletar(Long id) {
        if(!repository.existsById(id)){
              throw  new ResourceNotFoundException("Pagante não encontrado com o id " +id);
        }
        repository.deleteById(id);
    }
}
