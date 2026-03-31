package br.com.glage.trpgbestiario.controller.dto;

import br.com.glage.trpgbestiario.model.SubCaracteristica;

import java.util.List;

public record CaracteristicaDTO (
        String titulo,
        String descricao,
        List<SubCaracteristicaDTO> subCaracteristicas
){
}
