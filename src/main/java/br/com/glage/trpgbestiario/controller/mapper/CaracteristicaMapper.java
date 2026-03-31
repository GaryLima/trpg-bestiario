package br.com.glage.trpgbestiario.controller.mapper;

import br.com.glage.trpgbestiario.controller.dto.CaracteristicaDTO;
import br.com.glage.trpgbestiario.model.Caracteristica;
import br.com.glage.trpgbestiario.model.SubCaracteristica;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {
        SubCaracteristica.class
})
public interface CaracteristicaMapper {
    Caracteristica toEntity(CaracteristicaDTO dto);

    CaracteristicaDTO toDTO(Caracteristica entity);
}
