package com.biolab.jogo.service;

import com.biolab.jogo.DTOs.JogoRequest;
import com.biolab.jogo.DTOs.JogoResponse;
import com.biolab.jogo.entities.Jogo;
import com.biolab.jogo.repositories.JogoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository){this.jogoRepository = jogoRepository;}

    public JogoRequest pubJogo(JogoRequest request){
        Jogo jogo = new Jogo();
        jogo.setTitulo(request.getTitulo());
        jogo.setGenero(request.getGenero());
        jogo.setPreco(request.getPreco());
        jogo.setDtLancamento(LocalDate.now());
        jogoRepository.save(jogo);
        return request;
    }

    public static List<JogoResponse> mostrarJogo(){
        return jogoRepository.findAll().stream().map(jogo -> new JogoResponse
                (jogo.getId(), jogo.getTitulo(), jogo.getGenero(), jogo.getPreco(),
                        jogo.getDtLancamento())).toList();
    }




}
