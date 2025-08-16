package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicoCreateDTO(@NotBlank String titulo,
                              @NotBlank String mensaje,
                              String curso) {}
