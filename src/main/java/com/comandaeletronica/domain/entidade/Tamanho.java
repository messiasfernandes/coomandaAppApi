package com.comandaeletronica.domain.entidade;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@Entity
@Table(name = "tab_tamanhos")
public class Tamanho extends  EntidadeBase {

    @Column(length = 100, nullable = false)
    private String nome; // Ex: Broto, Média, Grande, Gigante
    @Positive
    private Integer maxSabores; // Ex: A gigante permite até 4 sabores
    @Column(precision = 10, scale = 2, columnDefinition = "decimal(10,2) default 0")
    private BigDecimal valorAdicional;
}
