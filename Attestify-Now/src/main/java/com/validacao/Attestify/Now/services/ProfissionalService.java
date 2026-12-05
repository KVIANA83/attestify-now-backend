
package com.validacao.Attestify.Now.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.validacao.Attestify.Now.dto.CreateProfissionalDTO;
import com.validacao.Attestify.Now.dto.ProfissionalDTO;
import com.validacao.Attestify.Now.exceptions.ValidacaoException;
import com.validacao.Attestify.Now.model.Profissional;
import com.validacao.Attestify.Now.repository.ProfissionalRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProfissionalService {

    private final ProfissionalRepository repository;

    // Listar todos os profissionais
    public List<ProfissionalDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Buscar profissional por ID
    public ProfissionalDTO pegarProfissionalPeloId(Long id) {
        Profissional profissional = repository.findById(id)
                .orElseThrow(() ->
                        new ValidacaoException("Profissional não encontrado."));

        return converterParaDTO(profissional);
    }

    // Buscar profissional por nome
    public List<ProfissionalDTO> pegarProfissionalPeloNome(String nomeCompleto) {
        return repository.findByNomeCompletoContainingIgnoreCase(nomeCompleto)
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Buscar profissional por cargo
    public List<ProfissionalDTO> pegarProfissionalPorCargo(String cargo) {
        return repository.findByCargoContainingIgnoreCase(cargo)
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    // Criar profissional
    public Profissional saveProfissional(CreateProfissionalDTO dto) {
        Profissional profissional = new Profissional();

        preencherProfissional(profissional, dto);

        return repository.save(profissional);
    }

    // Atualizar profissional
    public Profissional atualizarProfissional(
            CreateProfissionalDTO dto, Long id) {

        Profissional profissional = repository.findById(id)
                .orElseThrow(() ->
                        new ValidacaoException("Profissional não encontrado."));

        preencherProfissional(profissional, dto);

        return repository.save(profissional);
    }

    // Deletar profissional
    public void deletarProfissional(Long id) {
        Profissional profissional = repository.findById(id)
                .orElseThrow(() ->
                        new ValidacaoException("Profissional não encontrado."));

        repository.delete(profissional);
    }

    // Preencher os dados do profissional
    private void preencherProfissional(
            Profissional profissional, CreateProfissionalDTO dto) {

        profissional.setNomeCompleto(dto.getNomeCompleto());
        profissional.setDataNascimento(dto.getDataNascimento());
        profissional.setEndereco(dto.getEndereco());
        profissional.setSexo(dto.getSexo());
        profissional.setRg(dto.getRg());
        profissional.setCpf(String.valueOf(dto.getCpf()));
        profissional.setContato(dto.getContato());
        profissional.setEmail(dto.getEmail());
        profissional.setLogin(dto.getLogin());
        profissional.setSenha(dto.getSenha());
        profissional.setPerfilLogin(dto.getPerfilLogin());
        profissional.setInstituicao(dto.getInstituicao());
        profissional.setCargo(dto.getCargo());
    }

    // Converter entidade para DTO
    private ProfissionalDTO converterParaDTO(Profissional profissional) {
        return ProfissionalDTO.builder()
                .nomeCompleto(profissional.getNomeCompleto())
                .sexo(profissional.getSexo())
                .contato(profissional.getContato())
                .email(profissional.getEmail())
                .instituicao(profissional.getInstituicao())
                .cargo(profissional.getCargo())
                .perfilLogin(profissional.getPerfilLogin())
                .build();
    }
}
