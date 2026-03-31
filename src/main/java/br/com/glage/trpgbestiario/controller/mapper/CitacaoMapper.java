package br.com.glage.trpgbestiario.controller.mapper;

import br.com.glage.trpgbestiario.controller.dto.CitacaoDTO;
import br.com.glage.trpgbestiario.model.Citacao;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CitacaoMapper {

    Citacao toEntity(CitacaoDTO dto);

    CitacaoDTO toDTO(Citacao entity);
}
