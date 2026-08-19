package com.biolab.jogo.repositories;

import com.biolab.jogo.entities.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JogoRepository extends JpaRepository<Jogo, Long> {

    Jogo findJogoById (Long id);
}
