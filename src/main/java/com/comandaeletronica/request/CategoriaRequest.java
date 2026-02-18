package com.comandaeletronica.request;

import jakarta.validation.constraints.NotNull;

public record CategoriaRequest(Long id, @NotNull String categoria , boolean permiteConversao) {
}
