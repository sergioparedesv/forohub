package com.forohub.dto;

import java.time.LocalDateTime;

public record TopicoResponseDTO(Long id,
                                String titulo,
                                String mensaje,
                                String curso,
                                LocalDateTime fechaCreacion,
                                Long usuarioId,
                                String usuarioNombre) {}
