package com.comandaeletronica.dto;

import com.comandaeletronica.domain.entidade.Categoria;



public record CategoriaResponse(Long id, String categoria ,boolean permiteConversao) {
   public CategoriaResponse(Categoria categoria){
        this(categoria.getId(), categoria.getNome(), categoria.isPermitirConversao());
    }
}
