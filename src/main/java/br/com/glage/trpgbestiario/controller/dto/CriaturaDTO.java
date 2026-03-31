package br.com.glage.trpgbestiario.controller.dto;

import br.com.glage.trpgbestiario.model.Caracteristica;
import br.com.glage.trpgbestiario.model.Citacao;
import br.com.glage.trpgbestiario.model.Classe;
import br.com.glage.trpgbestiario.model.enums.Tamanho;
import br.com.glage.trpgbestiario.model.enums.Tendencia;
import org.w3c.dom.Text;

import java.util.List;

public record CriaturaDTO(
        String nome,
        String nd,
        CitacaoDTO citacao,
        String descricao,
        List<ClasseDTO> classes,
        Tamanho tamanho,
        Tendencia tendencia,
        List<CaracteristicaDTO> caracteristicas,
        String fonte
) {
}
