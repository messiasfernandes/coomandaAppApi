package com.comandaeletronica.domain.service;

import com.comandaeletronica.config.ModelMapper;
import com.comandaeletronica.domain.entidade.Categoria;
import com.comandaeletronica.domain.repository.CategoriaRepository;
import com.comandaeletronica.dto.CategoriaResponse;
import com.comandaeletronica.request.CategoriaRequest;
import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService  {
  @Autowired
  private CategoriaRepository categoriaRepository;

   private final ModelMapper catetegoriaMapper;

    public CategoriaService(ModelMapper catetegoriaMapper) {
        this.catetegoriaMapper = catetegoriaMapper;
    }
    @Transactional
    public List<CategoriaResponse> buscar() {
        return catetegoriaMapper.convertList(categoriaRepository.findAll(),CategoriaResponse::new);

    }
@Transactional
    public CategoriaResponse salvar(CategoriaRequest categoriaRequest){
        Categoria categoria = new Categoria(categoriaRequest);
        return  catetegoriaMapper.converter(categoriaRepository.save(categoria), CategoriaResponse::new);
    }
   @Transactional
    public CategoriaResponse editar( CategoriaRequest categoriaRequest){
         Categoria categoria= categoriaRepository.findById(categoriaRequest.id()).get();

           categoria.setNome    (categoriaRequest.categoria());
          categoria.setPermitirConversao(categoriaRequest.permiteConversao());

        return catetegoriaMapper.converter(categoriaRepository.save(categoria), CategoriaResponse::new);
    }



}
