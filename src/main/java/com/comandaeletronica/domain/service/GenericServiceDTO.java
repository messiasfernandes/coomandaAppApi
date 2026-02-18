package com.comandaeletronica.domain.service;

import org.springframework.data.domain.Page;

public interface GenericServiceDTO<T> {


    public Page<T> busscar() ;

}
