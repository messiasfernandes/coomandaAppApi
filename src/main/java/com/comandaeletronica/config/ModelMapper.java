package com.comandaeletronica.config;

import org.jspecify.annotations.NullMarked;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@NullMarked
@Component
public class ModelMapper {


    public <T, R> Page<R> convertPage(Page<T> source, Converter<T, R> converter) {
        return source.map(converter::convert);
    }

    public <T, R> R converter(T source, Converter<T, R> converter) {
        return converter.convert(source);
    }

    public <T, R> List<R> convertList(List<T> source, Converter<T, R> converter) {
        return source.stream().map(converter::convert).collect(Collectors.toList());
    }

    // Converter um set de entidades em um set de DTOs
    public <T, R> Set<R> convertSet(Set<T> source, Converter<T, R> converter) {
        return source.stream().map(converter::convert).collect(Collectors.toSet());
    }

    public <T, R> R convertSingle(T source, Converter<T, R> converter) {
        return converter.convert(source);
    }
}
