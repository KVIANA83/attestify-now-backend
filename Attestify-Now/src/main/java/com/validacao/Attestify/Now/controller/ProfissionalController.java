package com.validacao.Attestify.Now.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.validacao.Attestify.Now.dto.CreateProfissionalDTO;
import com.validacao.Attestify.Now.dto.ProfissionalDTO;
import com.validacao.Attestify.Now.model.Profissional;
import com.validacao.Attestify.Now.services.ProfissionalService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/profissionais")
public class ProfissionalController {

    private final ProfissionalService profissionalService;

    // Listar todos os profissionais
    // Realizado os testes unitários no postman, retornando o status 200 OK com a lista de profissionais cadastrados.
    @GetMapping("/listar")
    public ResponseEntity<List<ProfissionalDTO>> listarProfissionais() {

        return ResponseEntity.ok(profissionalService.listarTodos());
    }

    // Buscar profissional por ID
    // Realizado os testes unitários no postman, retornando o status 200 OK com o profissional que possui o ID informado na URL.
    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<ProfissionalDTO> buscarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(profissionalService.pegarProfissionalPeloId(id));
    }

    // Buscar profissional por nome
    // Realizado os testes unitários no postman, retornando o status 200 OK com a lista de profissionais que possuem o nome informado na URL.
    @GetMapping("/buscar/nome/{nome}")
    public ResponseEntity<List<ProfissionalDTO>> buscarPorNome(@PathVariable String nome) {

        return ResponseEntity.ok(profissionalService.pegarProfissionalPeloNome(nome));
    }

    // Buscar profissional por cargo
    // Realizado os testes unitários no postman, retornando o status 200 OK com a lista de profissionais que possuem o cargo informado na URL.
    @GetMapping("/buscar/cargo/{cargo}")
    public ResponseEntity<List<ProfissionalDTO>> buscarPorCargo(@PathVariable String cargo) {

        return ResponseEntity.ok(profissionalService.pegarProfissionalPorCargo(cargo));
    }

    // Criar profissional
    // Realizado os testes unitários no postman, retornando o status 204 No Content, pois o profissional foi criado com sucesso.
    @PostMapping("/criar")
    public ResponseEntity<Void> criarProfissional(
            @Valid @RequestBody CreateProfissionalDTO dto) {

        profissionalService.saveProfissional(dto);

        return ResponseEntity.noContent().build();
    }

    // Atualizar profissional
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Profissional> atualizarProfissional(
            @PathVariable Long id,
            @Valid @RequestBody CreateProfissionalDTO dto) {

        return ResponseEntity.ok(profissionalService.atualizarProfissional(dto, id));
    }

    // Deletar profissional
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarProfissional(@PathVariable Long id) {

        profissionalService.deletarProfissional(id);

        return ResponseEntity.noContent().build();
    }

}