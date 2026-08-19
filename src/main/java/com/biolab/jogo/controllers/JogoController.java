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
    private final JogoRepository jogoRepository;

    public JogoController(JogoService jogoService, JogoRepository jogoRepository) {
        this.jogoService = jogoService;
        this.jogoRepository = jogoRepository;
    }

    @PostMapping
    public ResponseEntity<?> pubJogo(@Valid @RequestBody JogoRequest req){
        jogoService.pubJogo(req);
        return ResponseEntity.ok("O jogo foi publicado!" + jogoService.pubJogo(req));
    }

    @GetMapping
    public ResponseEntity<List<JogoResponse>> mostrar() {
        return ResponseEntity.ok(JogoService.mostrarJogo());
    }




}
