package br.com.backend.projetoexemplo.domain.mappers;

import br.com.backend.projetoexemplo.domain.Tecnico;
import br.com.backend.projetoexemplo.domain.dtos.TecnicoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TecnicoMapper {
    TecnicoMapper INSTANCE = Mappers.getMapper(TecnicoMapper.class);

    @Mapping(target = "chamados", ignore = true)
    Tecnico toEntity(TecnicoDTO dto);

    TecnicoDTO toDto(Tecnico entity);
}
