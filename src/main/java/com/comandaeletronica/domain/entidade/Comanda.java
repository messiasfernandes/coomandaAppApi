package com.comandaeletronica.domain.entidade;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@Entity
@Table(name = "tab_comandas")
public class Comanda extends  EntidadeBase {

    @OneToMany( fetch = FetchType.LAZY , mappedBy = "comanda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemComanda> itemComandas= new ArrayList<>();
}


