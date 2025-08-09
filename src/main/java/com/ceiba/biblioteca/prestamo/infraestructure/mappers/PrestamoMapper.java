package com.ceiba.biblioteca.prestamo.infraestructure.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoExitosoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PrestamoMapper {

    PrestamoDTO toDto(Prestamo prestamo);

    List<PrestamoDTO> toDtoList(List<Prestamo> prestamos);

    Prestamo toPrestamo(PrestamoRequest prestamoRequest);

    PrestamoExitosoDTO toPrestamoExitosoDTO(Prestamo prestamo);
}
