package com.comandaeletronica.domain.entidade;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
@Getter
@Setter
@Entity
@Table(name = "tab_itenscomanda")
public class ItemComanda extends  EntidadeBase {



        @ManyToOne(fetch = FetchType.LAZY)
        private Comanda comanda;

        @ManyToOne(fetch = FetchType.LAZY)
        private Produto produto; // Pode ser a "Pizza" genérica ou uma "Bebida"

        @ManyToOne(fetch = FetchType.LAZY)
        private Tamanho tamanho; // Preenchido apenas se for pizza

        @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
        @JoinTable(
                name = "item_pedido_sabores", // Nome da tabela de ligação
                joinColumns = @JoinColumn(name = "item_pedido_id"), // Chave estrangeira para ItemPedido
                inverseJoinColumns = @JoinColumn(name = "sabor_id")) // Chave estrangeira para Sabor
        private List<Sabor> sabores; // Lista para suportar Meio a Meio, 1/3, etc.
        @Positive
        private Integer quantidade;
        @Column(precision = 10, scale = 2, columnDefinition = "decimal(10,2) default 0")
        private BigDecimal precoUnitario; // Preço calculado no momento da venda (imutável)
        @Column(length = 150)
        private String observacoes;
    }
