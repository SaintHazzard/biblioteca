package com.ceiba.biblioteca.prestamo.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ceiba.biblioteca.prestamo.domain.exeptions.InvalidTipoUsuarioException;
import com.ceiba.biblioteca.prestamo.domain.exeptions.InvitadoYaTienePrestamoException;
import com.ceiba.biblioteca.prestamo.domain.exeptions.PrestamoNotFoundException;
import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.port.PrestamoRepository;
import com.ceiba.biblioteca.typeusers.domain.model.UserType;

/**
 * Prueba unitaria para el servicio de dominio de préstamos
 */
@ExtendWith(MockitoExtension.class)
public class PrestamoDomainServiceTest {

    @Mock
    private PrestamoRepository prestamoRepository;

    @InjectMocks
    private PrestamoDomainServiceImpl prestamoDomainService;

    private Prestamo prestamoAfiliado;
    private Prestamo prestamoInvitado;

    @BeforeEach
    void setUp() {
        prestamoAfiliado = new Prestamo();
        prestamoAfiliado.setId(1L);
        prestamoAfiliado.setIsbn("BRRRR0001");
        prestamoAfiliado.setIdentificacionUsuario("1234567890");
        prestamoAfiliado.setTipoUsuario(UserType.AFILIADO.getId());

        prestamoInvitado = new Prestamo();
        prestamoInvitado.setId(2L);
        prestamoInvitado.setIsbn("BRRRR0002");
        prestamoInvitado.setIdentificacionUsuario("9876543210");
        prestamoInvitado.setTipoUsuario(UserType.INVITADO.getId());
    }

    /**
     * Método auxiliar para calcular fechas excluyendo fines de semana
     */
    private LocalDate addDaysSkippingWeekends(LocalDate date, int days) {
        LocalDate result = date;
        int addedDays = 0;
        while (addedDays < days) {
            result = result.plusDays(1);
            if (!(result.getDayOfWeek() == DayOfWeek.SATURDAY || result.getDayOfWeek() == DayOfWeek.SUNDAY)) {
                addedDays++;
            }
        }
        return result;
    }

    @Test
    @DisplayName("deberia crear préstamo para usuario afiliado correctamente")
    void crearPrestamoAfiliadoTest() {
        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamoAfiliado);

        Prestamo resultado = prestamoDomainService.crearPrestamo(prestamoAfiliado);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getIsbn()).isEqualTo("BRRRR0001");
        assertThat(resultado.getTipoUsuario()).isEqualTo(UserType.AFILIADO.getId());

        LocalDate fechaEsperada = addDaysSkippingWeekends(LocalDate.now(), 10);
        LocalDate fechaCalculada = resultado.getFechaMaximaDevolucion().toLocalDate();
        assertThat(fechaCalculada).isEqualTo(fechaEsperada);
    }

    @Test
    @DisplayName("deberia crear préstamo para usuario empleado correctamente")
    void crearPrestamoEmpleadoTest() {
        Prestamo prestamoEmpleado = new Prestamo();
        prestamoEmpleado.setId(3L);
        prestamoEmpleado.setIsbn("ISBN003");
        prestamoEmpleado.setIdentificacionUsuario("5555555555");
        prestamoEmpleado.setTipoUsuario(UserType.EMPLEADO.getId());

        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamoEmpleado);

        Prestamo resultado = prestamoDomainService.crearPrestamo(prestamoEmpleado);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getTipoUsuario()).isEqualTo(UserType.EMPLEADO.getId());

        LocalDate fechaEsperada = addDaysSkippingWeekends(LocalDate.now(), 8);
        LocalDate fechaCalculada = resultado.getFechaMaximaDevolucion().toLocalDate();
        assertThat(fechaCalculada).isEqualTo(fechaEsperada);
    }

    @Test
    @DisplayName("deberia lanzar excepción cuando un invitado intenta un segundo préstamo")
    void rechazarSegundoPrestamoInvitadoTest() {
        when(prestamoRepository.existsByIdentificacionUsuarioAndTipoUsuario(
                anyString(), anyInt())).thenReturn(true);

        assertThrows(InvitadoYaTienePrestamoException.class, () -> {
            prestamoDomainService.crearPrestamo(prestamoInvitado);
        });
    }

    @Test
    @DisplayName("deberia lanzar excepción cuando se usa un tipo de usuario inválido")
    void rechazarTipoUsuarioInvalidoTest() {
        Prestamo prestamoInvalido = new Prestamo();
        prestamoInvalido.setIsbn("ISBN004");
        prestamoInvalido.setIdentificacionUsuario("1122334455");

        assertThrows(InvalidTipoUsuarioException.class, () -> {
            prestamoDomainService.crearPrestamo(prestamoInvalido);
        });
    }

    @Test
    @DisplayName("deberia obtener un préstamo por ID correctamente")
    void obtenerPrestamoTest() {
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamoAfiliado));

        Prestamo resultado = prestamoDomainService.obtenerPrestamo(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getIsbn()).isEqualTo("BRRRR0001");
    }

    @Test
    @DisplayName("deberia lanzar excepción cuando se busca un préstamo que no existe")
    void prestamoNoEncontradoTest() {
        when(prestamoRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(PrestamoNotFoundException.class, () -> {
            prestamoDomainService.obtenerPrestamo(999L);
        });
    }
}
