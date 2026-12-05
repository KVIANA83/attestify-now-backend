package com.validacao.Attestify.Now.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.validacao.Attestify.Now.model.Profissional;

@Repository
public interface ProfissionalRepository extends JpaRepository<Profissional, Long>{
    
    List<Profissional> findByNomeCompletoContainingIgnoreCase(String nomeCompleto);
    
    /*
    List<Profissional> findByCargo(String cargo);
    */
   List<Profissional> findByCargoContainingIgnoreCase(String cargo);
}