package com.forohub.api.controller;

import com.forohub.api.domain.curso.Curso;
import com.forohub.api.domain.curso.CursoRepository;
import com.forohub.api.domain.dto.DatosActualizarTopico;
import com.forohub.api.domain.dto.DtosRegistroTopico;
import com.forohub.api.domain.dto.DtoRegistroTopico;
import com.forohub.api.domain.topico.EstadoTopico;
import com.forohub.api.domain.topico.Topico;
import com.forohub.api.domain.topico.TopicoRepository;
import com.forohub.api.domain.usuario.Usuario;
import com.forohub.api.domain.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Crear un nuevo tópico
    @PostMapping
    @Transactional
    public ResponseEntity<DtoRegistroTopico> crear(@RequestBody @Valid DtosRegistroTopico datos) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.status(409).build();
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String correo = auth.getName();
        Usuario autor = usuarioRepository.findByCorreoElectronico(correo)
                .orElseThrow(() -> new RuntimeException("Usuario autenticado no encontrado"));

        Topico t = new Topico();
        t.setTitulo(datos.titulo());
        t.setMensaje(datos.mensaje());
        t.setFechaCreacion(LocalDateTime.now());
        t.setStatus(datos.status() != null ? datos.status() : EstadoTopico.ABIERTO);
        t.setAutor(autor);

        Curso curso = cursoRepository.findAll().stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(datos.curso()))
                .findFirst()
                .orElseGet(() -> {
                    Curso c = new Curso();
                    c.setNombre(datos.curso());
                    c.setCategoria("GENERAL");
                    return cursoRepository.save(c);
                });
        t.setCurso(curso);

        topicoRepository.save(t);

        DtoRegistroTopico response = new DtoRegistroTopico(
                t.getId(),
                t.getTitulo(),
                t.getMensaje(),
                t.getAutor().getNombre(),
                t.getCurso().getNombre(),
                t.getStatus(),
                t.getFechaCreacion()
        );

        return ResponseEntity.status(201).body(response);
    }

    // Listar todos los tópicos
    @GetMapping
    public ResponseEntity<List<DtoRegistroTopico>> listar() {
        List<DtoRegistroTopico> listaDto = topicoRepository.findAll().stream()
                .map(t -> new DtoRegistroTopico(
                        t.getId(),
                        t.getTitulo(),
                        t.getMensaje(),
                        t.getAutor().getNombre(),
                        t.getCurso().getNombre(),
                        t.getStatus(),
                        t.getFechaCreacion()
                ))
                .toList();

        return ResponseEntity.ok(listaDto);
    }

    // Detalle de un tópico
    @GetMapping("/{id}")
    public ResponseEntity<DtoRegistroTopico> detalle(@PathVariable Long id) {
        Optional<Topico> opt = topicoRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.status(404).build();

        Topico t = opt.get();
        DtoRegistroTopico response = new DtoRegistroTopico(
                t.getId(),
                t.getTitulo(),
                t.getMensaje(),
                t.getAutor().getNombre(),
                t.getCurso().getNombre(),
                t.getStatus(),
                t.getFechaCreacion()
        );

        return ResponseEntity.ok(response);
    }

    // Actualizar un tópico
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DtoRegistroTopico> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        Optional<Topico> opt = topicoRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.status(404).build();

        Topico t = opt.get();
        if (!t.getTitulo().equals(datos.titulo()) || !t.getMensaje().equals(datos.mensaje())) {
            if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
                return ResponseEntity.status(409).build();
            }
        }

        t.setTitulo(datos.titulo());
        t.setMensaje(datos.mensaje());
        t.setStatus(datos.status());
        topicoRepository.save(t);

        DtoRegistroTopico response = new DtoRegistroTopico(
                t.getId(),
                t.getTitulo(),
                t.getMensaje(),
                t.getAutor().getNombre(),
                t.getCurso().getNombre(),
                t.getStatus(),
                t.getFechaCreacion()
        );

        return ResponseEntity.ok(response);
    }

    // Eliminar un tópico
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Topico> opt = topicoRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.status(404).build();

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}