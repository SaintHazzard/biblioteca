package com.ceiba.biblioteca.prestamo.domain.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.ceiba.biblioteca.prestamo.domain.exeptions.InvalidTipoUsuarioException;
import com.ceiba.biblioteca.prestamo.domain.exeptions.InvitadoYaTienePrestamoException;
import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.port.PrestamoRepository;
import com.ceiba.biblioteca.typeusers.domain.model.UserType;

import com.ceiba.biblioteca.prestamo.domain.exeptions.PrestamoNotFoundException;

@Service
public class PrestamoDomainServiceImpl implements PrestamoDomainService {

    private final PrestamoRepository prestamoRepository;

    private static final String MENSAJE_TIPO_USUARIO_NO_PERMITIDO = "Tipo de usuario no permitido en la biblioteca";

    public PrestamoDomainServiceImpl(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    @Override
    public Prestamo crearPrestamo(Prestamo datos) {
        // 1. Obtener el tipo de usuario usando el enum
        int tipoUsuarioId;
        try {
            tipoUsuarioId = datos.getTipoUsuario();
        } catch (NumberFormatException e) {
            throw new InvalidTipoUsuarioException(MENSAJE_TIPO_USUARIO_NO_PERMITIDO);
        }

        UserType userType = validarYObtenerTipoUsuario(tipoUsuarioId);

        // 2. Validar si el usuario ya tiene préstamo (solo para invitados)
        validarPrestamoExistente(datos, userType);

        // 3. Crear el préstamo
        Prestamo prestamo = datos;
        prestamo.setTipoUsuario(userType.getId());

        // 4. Calcular fecha máxima de devolución
        LocalDateTime fechaMaximaDevolucion = calcularFechaMaximaDevolucion(userType.getDiasPrestamo());
        prestamo.setFechaMaximaDevolucion(fechaMaximaDevolucion);

        // 5. Guardar el préstamo
        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);

        // 6. Retornar DTO de respuesta
        return prestamoGuardado;
    }


    /**
     * Obtiene un préstamo por su ID
     * 
     * @param id ID del préstamo
     * @return préstamo encontrado
     * @throws PrestamoNotFoundException si no se encuentra el préstamo
     */
    @Override
    public Prestamo obtenerPrestamo(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new PrestamoNotFoundException(id));
    }

    /**
     * Valida y obtiene el tipo de usuario según el ID proporcionado
     * 
     * @param tipoUsuarioId ID del tipo de usuario como entero
     * @return UserType encontrado
     * @throws InvalidTipoUsuarioException si el tipo de usuario no existe
     */
    private UserType validarYObtenerTipoUsuario(int tipoUsuarioId) {
        UserType userType = UserType.getById(tipoUsuarioId);
        if (userType == null) {
            throw new InvalidTipoUsuarioException(MENSAJE_TIPO_USUARIO_NO_PERMITIDO);
        }
        return userType;
    }

    /**
     * Valida si el usuario ya tiene un préstamo (solo aplica para usuarios
     * invitados)
     * 
     * @param prestamoRequest solicitud de préstamo
     * @param userType        tipo de usuario
     * @throws InvitadoYaTienePrestamoException si el usuario invitado ya tiene un
     *                                          préstamo
     */
    private void validarPrestamoExistente(Prestamo prestamo, UserType userType) {
        if (userType == UserType.INVITADO) {
            boolean yaTienePrestamo = prestamoRepository.existsByIdentificacionUsuarioAndTipoUsuario(
                    prestamo.getIdentificacionUsuario(), userType.getId());

            if (yaTienePrestamo) {
                throw new InvitadoYaTienePrestamoException(prestamo.getIdentificacionUsuario());
            }
        }
    }

    /**
     * Calcula la fecha máxima de devolución basada en los días de préstamo
     * excluyendo fines de semana
     * 
     * @param diasPrestamo días de préstamo según tipo de usuario
     * @return fecha máxima de devolución
     */
    private LocalDateTime calcularFechaMaximaDevolucion(int diasPrestamo) {
        LocalDate fecha = LocalDate.now();
        int diasAgregados = 0;

        while (diasAgregados < diasPrestamo) {
            fecha = fecha.plusDays(1);
            if (!esFinDeSemana(fecha)) {
                diasAgregados++;
            }
        }

        return fecha.atStartOfDay();
    }

    /**
     * Determina si una fecha cae en fin de semana
     * 
     * @param fecha fecha a evaluar
     * @return true si es sábado o domingo, false en caso contrario
     */
    private boolean esFinDeSemana(LocalDate fecha) {
        return fecha.getDayOfWeek() == DayOfWeek.SATURDAY || fecha.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

}
