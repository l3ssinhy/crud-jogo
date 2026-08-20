package com.biolab.jogo.controllers;

import com.biolab.jogo.DTOs.JogoRequest;
import com.biolab.jogo.DTOs.JogoResponse;
import com.biolab.jogo.repositories.JogoRepository;
import com.biolab.jogo.service.JogoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("jogo")
public class JogoController {

    private final JogoService jogoService;


    public JogoController(JogoService jogoService, JogoRepository jogoRepository) {
        this.jogoService = jogoService;
    }

    @PostMapping
    public ResponseEntity<?> pubJogo(@Valid @RequestBody JogoRequest req){
        return ResponseEntity.ok("O jogo foi publicado!" + jogoService.pubJogo(req));
    }

    @GetMapping
    public ResponseEntity<List<JogoResponse>> mostrar() {
        return ResponseEntity.ok(jogoService.mostrarJogo());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mudarJogo(@PathVariable("id") Long id, @Valid @RequestBody
    JogoRequest req){
        return ResponseEntity.ok(jogoService.mudarJogo(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarId(@PathVariable("id") Long id){
        return ResponseEntity.ok(jogoService.deletarId(id));
    }
}
