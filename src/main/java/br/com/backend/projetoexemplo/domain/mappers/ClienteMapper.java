package br.com.backend.projetoexemplo.domain.mappers;

import br.com.backend.projetoexemplo.domain.Cliente;
import br.com.backend.projetoexemplo.domain.dtos.ClienteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    @Mapping(target = "chamados", ignore = true)
    Cliente toEntity(ClienteDTO dto);

    ClienteDTO toDto(Cliente entity);
}
