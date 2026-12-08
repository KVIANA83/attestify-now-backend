package com.validacao.Attestify.Now.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(name = "administradores")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Administradores extends Usuario {
    
    /*
    @Column
    private String nomeCompleto;
    */

    @Column
    private String cargo;
    
    @ManyToOne
    @JoinColumn(name = "fk_atestado_id_atestado")
    private Atestado atestado;

}