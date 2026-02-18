package com.comandaeletronica.controller;

import com.comandaeletronica.domain.service.CategoriaService;
import com.comandaeletronica.dto.CategoriaResponse;
import com.comandaeletronica.request.CategoriaRequest;
import jakarta.validation.Valid;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@NullMarked
@RequestMapping("/categorias")
@RestController
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>>listar(){
        return  ResponseEntity.status(HttpStatus.OK).body(categoriaService.buscar());
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse>criar(@RequestBody @Valid CategoriaRequest categoriaRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.salvar(categoriaRequest));
    }

    @PutMapping
    public ResponseEntity<CategoriaResponse>editar(@RequestBody @Valid CategoriaRequest categoriaRequest){
        return ResponseEntity.status(HttpStatus.OK).body(categoriaService.editar(categoriaRequest));
    }
}
