package com.comandaeletronica.domain.entidade;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "tab_produtos")
public class Produto extends  EntidadeBase {


    @Column(length = 120, nullable = false)
    private String nome;
    @Column(precision = 10, scale = 2, columnDefinition = "decimal(10,2) default 0", nullable = false)
    private BigDecimal precoBase;
    @ManyToOne( fetch = FetchType.LAZY, optional = true)
    private Categoria categoria;
    private Boolean isPizza;
}
