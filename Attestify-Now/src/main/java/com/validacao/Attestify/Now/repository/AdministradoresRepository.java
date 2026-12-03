
package com.validacao.Attestify.Now.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.validacao.Attestify.Now.model.Administradores;

@Repository
public interface AdministradoresRepository extends JpaRepository<Administradores, Long> {

    List<Administradores> findByNomeCompletoContainingIgnoreCase(String nomeCompleto);

    List<Administradores> findByCargo(String cargo);

    Optional<Administradores> findByLogin(String login);
}
