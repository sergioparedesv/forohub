package com.forohub.service;

import com.forohub.domain.Topico;
import com.forohub.domain.Usuario;
import com.forohub.dto.TopicoCreateDTO;
import com.forohub.dto.TopicoResponseDTO;
import com.forohub.dto.TopicoUpdateDTO;
import com.forohub.repository.TopicoRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public List<TopicoResponseDTO> listar() {
        return topicoRepository.findAll().stream().map(this::toDTO).toList();
    }

    public TopicoResponseDTO crear(TopicoCreateDTO dto) {
        Usuario usuario = currentUser();
        Topico topico = new Topico(dto.titulo(), dto.mensaje(), dto.curso(), usuario);
        topicoRepository.save(topico);
        return toDTO(topico);
    }

    public TopicoResponseDTO actualizar(Long id, TopicoUpdateDTO dto) {
        Usuario usuario = currentUser();
        Topico topico = topicoRepository.findById(id).orElseThrow();
        if (!topico.getUsuario().getId().equals(usuario.getId())) {
            throw new AccessDeniedException("No es propietario");
        }
        topico.setTitulo(dto.titulo());
        topico.setMensaje(dto.mensaje());
        topico.setCurso(dto.curso());
        topicoRepository.save(topico);
        return toDTO(topico);
    }

    public void eliminar(Long id) {
        Usuario usuario = currentUser();
        Topico topico = topicoRepository.findById(id).orElseThrow();
        if (!topico.getUsuario().getId().equals(usuario.getId())) {
            throw new AccessDeniedException("No es propietario");
        }
        topicoRepository.delete(topico);
    }

    public Usuario currentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Usuario usuario) {
            return usuario;
        }
        throw new AccessDeniedException("Usuario no autenticado");
    }

    private TopicoResponseDTO toDTO(Topico topico) {
        return new TopicoResponseDTO(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso(),
                topico.getFechaCreacion(),
                topico.getUsuario().getId(),
                topico.getUsuario().getNombre()
        );
    }
}
