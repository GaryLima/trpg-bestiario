package br.com.glage.trpgbestiario.controller.mapper;

import br.com.glage.trpgbestiario.controller.dto.CriaturaDTO;
import br.com.glage.trpgbestiario.model.Criatura;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {
        CaracteristicaMapper.class,
        CitacaoMapper.class,
        ClasseMapper.class
})
public interface CriaturaMapper {

    Criatura toEntity(CriaturaDTO dto);

    CriaturaDTO toDTO(Criatura entity);
}
