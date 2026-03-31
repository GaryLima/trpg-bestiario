package br.com.glage.trpgbestiario.controller.mapper;

import br.com.glage.trpgbestiario.controller.dto.ClasseDTO;
import br.com.glage.trpgbestiario.model.Classe;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClasseMapper {

    Classe toEntity(ClasseDTO dto);

    ClasseDTO toDTO(Classe entity);
}
