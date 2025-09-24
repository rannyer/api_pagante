package com.aula.projeto_pagable.controllers;

import com.aula.projeto_pagable.dtos.PaganteDTO;
import com.aula.projeto_pagable.services.PaganteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pagantes")
public class PaganteController {
    private final PaganteService service;

    public PaganteController(PaganteService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PaganteDTO>> listarTodos(){
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaganteDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<PaganteDTO> criar(@Valid @RequestBody PaganteDTO dto){
        PaganteDTO criado =  service.criar(dto);

        return ResponseEntity.created(URI.create("/api/pagantes/" + criado.getId())).body(criado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
