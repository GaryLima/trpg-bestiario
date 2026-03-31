package br.com.glage.trpgbestiario.service;

import br.com.glage.trpgbestiario.model.Criatura;
import br.com.glage.trpgbestiario.repository.CriaturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CriaturaService {

    private final CriaturaRepository criaturaRepository;

    public void salvar(Criatura criatura) {
        criaturaRepository.save(criatura);
    }

    public Optional<Criatura> buscarPorNome(String nome) {
        return criaturaRepository.findCriaturaByNome(nome);
    }

    public List<Criatura> listarCriaturas() {
        return criaturaRepository.findAll();
    }

    public void deletar(Criatura criatura) {
        criaturaRepository.delete(criatura);
    }

    public void atualizar(Criatura criatura) {
        criaturaRepository.save(criatura);
    }
}
