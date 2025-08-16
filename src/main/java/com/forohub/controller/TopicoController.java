package com.forohub.controller;

import com.forohub.dto.TopicoCreateDTO;
import com.forohub.dto.TopicoResponseDTO;
import com.forohub.dto.TopicoUpdateDTO;
import com.forohub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @GetMapping
    public List<TopicoResponseDTO> listar() {
        return topicoService.listar();
    }

    @PostMapping
    public ResponseEntity<TopicoResponseDTO> crear(@RequestBody @Valid TopicoCreateDTO dto) {
        TopicoResponseDTO response = topicoService.crear(dto);
        return ResponseEntity.created(URI.create("/topicos/" + response.id())).body(response);
    }

    @PutMapping("/{id}")
    public TopicoResponseDTO actualizar(@PathVariable Long id, @RequestBody @Valid TopicoUpdateDTO dto) {
        return topicoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
        return ResponseEntity.ok().build();
    }
}
