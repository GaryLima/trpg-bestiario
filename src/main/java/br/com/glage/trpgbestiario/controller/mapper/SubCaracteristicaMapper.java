package br.com.glage.trpgbestiario.controller.mapper;

import br.com.glage.trpgbestiario.controller.dto.SubCaracteristicaDTO;
import br.com.glage.trpgbestiario.model.SubCaracteristica;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubCaracteristicaMapper {
    SubCaracteristica toEntity(SubCaracteristicaDTO dto);

    SubCaracteristicaDTO toDTO(SubCaracteristica entity);
}
