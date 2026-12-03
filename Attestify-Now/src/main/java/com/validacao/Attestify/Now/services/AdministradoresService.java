package com.validacao.Attestify.Now.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.validacao.Attestify.Now.dto.AdministradoresDTO;
import com.validacao.Attestify.Now.dto.CreateAdministradorDTO;
import com.validacao.Attestify.Now.exceptions.ValidacaoException;
import com.validacao.Attestify.Now.model.Administradores;
import com.validacao.Attestify.Now.repository.AdministradoresRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdministradoresService {

    private final AdministradoresRepository repository;

    public List<AdministradoresDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public AdministradoresDTO buscarPorId(Long id) {
        Administradores administrador = repository.findById(id)
                .orElseThrow(() ->
                        new ValidacaoException("Administrador não encontrado."));

        return converterParaDTO(administrador);
    }

    public List<AdministradoresDTO> buscarPorNome(String nomeCompleto) {
        List<Administradores> administradores =
                repository.findByNomeCompletoContainingIgnoreCase(nomeCompleto);

        if (administradores.isEmpty()) {
            throw new ValidacaoException("Administrador não encontrado.");
        }

        return administradores.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public List<AdministradoresDTO> buscarPorCargo(String cargo) {
        List<Administradores> administradores =
                repository.findByCargo(cargo);

        if (administradores.isEmpty()) {
            throw new ValidacaoException("Administrador não encontrado.");
        }

        return administradores.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public void salvar(CreateAdministradorDTO dto) {
        Administradores administrador = new Administradores();

        administrador.setNomeCompleto(dto.getNomeCompleto());
        administrador.setDataNascimento(dto.getDataNascimento());
        administrador.setEndereco(dto.getEndereco());
        administrador.setSexo(dto.getSexo());
        administrador.setRg(dto.getRg());
        administrador.setCpf(dto.getCpf());
        administrador.setContato(dto.getContato());
        administrador.setEmail(dto.getEmail());
        administrador.setLogin(dto.getLogin());
        administrador.setSenha(dto.getSenha());
        administrador.setPerfilLogin(dto.getPerfilLogin());
        administrador.setInstituicao(dto.getInstituicao());
        administrador.setCargo(dto.getCargo());

        repository.save(administrador);
    }

    public AdministradoresDTO atualizar(Long id, CreateAdministradorDTO dto) {
        Administradores administrador = repository.findById(id)
                .orElseThrow(() ->
                        new ValidacaoException("Administrador não encontrado."));

        administrador.setNomeCompleto(dto.getNomeCompleto());
        administrador.setDataNascimento(dto.getDataNascimento());
        administrador.setEndereco(dto.getEndereco());
        administrador.setSexo(dto.getSexo());
        administrador.setRg(dto.getRg());
        administrador.setCpf(dto.getCpf());
        administrador.setContato(dto.getContato());
        administrador.setEmail(dto.getEmail());
        administrador.setLogin(dto.getLogin());
        administrador.setSenha(dto.getSenha());
        administrador.setPerfilLogin(dto.getPerfilLogin());
        administrador.setInstituicao(dto.getInstituicao());
        administrador.setCargo(dto.getCargo());

        Administradores atualizado = repository.save(administrador);

        return converterParaDTO(atualizado);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ValidacaoException("Administrador não encontrado.");
        }

        repository.deleteById(id);
    }

    private AdministradoresDTO converterParaDTO(Administradores administrador) {
        return AdministradoresDTO.builder()
                .nomeCompleto(administrador.getNomeCompleto())
                .sexo(administrador.getSexo())
                .contato(administrador.getContato())
                .email(administrador.getEmail())
                .instituicao(administrador.getInstituicao())
                .cargo(administrador.getCargo())
                .build();
    }
}
