package com.ceiba.biblioteca.typeusers.infraestructure.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.ceiba.biblioteca.typeusers.domain.model.TypeUser;
import com.ceiba.biblioteca.typeusers.infraestructure.dto.TypeUserDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TypeUserMapper {
    
    TypeUserDTO toDto(TypeUser typeUser);
    List<TypeUserDTO> toDtoList(List<TypeUser> typeUsers);
}
