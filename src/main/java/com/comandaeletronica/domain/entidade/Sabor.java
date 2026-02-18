package com.comandaeletronica.domain.entidade;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Setter
@Getter
@Builder
@Entity
@Table(name = "tab_sabores")
public class Sabor extends  EntidadeBase {

    @Column(length = 100, nullable = false)
    private String nome; // Ex: Broto, Média, Grande, Gigante

    private BigDecimal valorAdicional;

}
