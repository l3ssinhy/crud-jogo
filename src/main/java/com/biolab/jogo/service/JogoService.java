package com.biolab.jogo.service;

import com.biolab.jogo.DTOs.JogoRequest;
import com.biolab.jogo.DTOs.JogoResponse;
import com.biolab.jogo.entities.Jogo;
import com.biolab.jogo.repositories.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository){this.jogoRepository = jogoRepository;}

    // Método responsável por publicar o jogo, cria uma nova entidade e salva ela dentro do
    //  Banco (POST)
    public JogoRequest pubJogo(JogoRequest request){
        Jogo jogo = new Jogo();
        jogo.setTitulo(request.getTitulo());
        jogo.setGenero(request.getGenero());
        jogo.setPreco(request.getPreco());
        jogo.setDtLancamento(request.getDtLancamento());
        jogoRepository.save(jogo);
        return request;
    }

    // Método responsável por mostrar o jogo, vai buscar todos os jogos cadastrados no Banco
    //  e mostra para o usuário (GET)
    public List<JogoResponse> mostrarJogo(){
        return jogoRepository.findAll().stream().map(jogo -> new JogoResponse
                (jogo.getId(), jogo.getTitulo(), jogo.getGenero(), jogo.getPreco(),
                        jogo.getDtLancamento())).toList();
    }

    // Método responsável por mudar ou alterar as informações do jogo, altera uma entidade
    // já existente mudando os campos dentro dela e salva novamente no Banco (PUT)
    public String mudarJogo(Long id, JogoRequest jogoAlterado){
        Jogo jogo = jogoRepository.findById(id).orElseThrow();

        jogo.setTitulo(jogoAlterado.getTitulo());
        jogo.setGenero(jogoAlterado.getGenero());
        jogo.setPreco(jogoAlterado.getPreco());
        jogo.setDtLancamento(jogoAlterado.getDtLancamento());

        jogoRepository.save(jogo);
        return "Jogo alterado";
    }

    // Método responsável por deletar o jogo, ele verifica se o jogo existe baseado no ID
    // que ele recebeu, caso o jogo exista ele apaga do Banco ou informa que aquele ID não
    // existe (DELETE)
    public String deletarId(Long id){
        Optional<Jogo> jogo = jogoRepository.findById(id);

        if (jogo.isEmpty()) {
            return "Esse jogo não foi publicado";
        } else {
            jogoRepository.deleteById(id);
            return "Jogo excluído";
        }
    }
}
