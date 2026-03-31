package br.com.glage.trpgbestiario.repository;

import br.com.glage.trpgbestiario.model.Criatura;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CriaturaRepository extends MongoRepository<Criatura,String> {
    Optional<Criatura> findCriaturaByNome(String nome);
}
