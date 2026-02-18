package com.comandaeletronica.domain.entidade;

import com.comandaeletronica.request.CategoriaRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ta_categorias")
@Getter
@Setter
public class Categoria  extends EntidadeBase {


    @Column(nullable = false)
    private String nome;

    @Column(name = "permitir_conversao", columnDefinition = "boolean default false")
    private boolean permitirConversao = false;

    public Categoria(CategoriaRequest categoriaRequest) {
         this.nome= categoriaRequest.categoria().substring(0, 1).toUpperCase() + categoriaRequest.categoria().substring(1).toLowerCase();
         this.permitirConversao= categoriaRequest.permiteConversao();
    }
    public  Categoria(){

    }

}