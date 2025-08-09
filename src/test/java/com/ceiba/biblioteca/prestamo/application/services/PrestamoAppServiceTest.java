package com.ceiba.biblioteca.prestamo.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.service.PrestamoDomainService;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoExitosoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoRequest;
import com.ceiba.biblioteca.prestamo.infraestructure.mappers.PrestamoMapper;
import com.ceiba.biblioteca.typeusers.domain.model.UserType;


@ExtendWith(MockitoExtension.class)
public class PrestamoAppServiceTest {

    @Mock
    private PrestamoDomainService prestamoDomainService;
    
    @Mock
    private PrestamoMapper prestamoMapper;
    
    @InjectMocks
    private PrestamoAppService prestamoAppService;
    
    private PrestamoRequest prestamoRequest;
    private PrestamoRequest prestamoSolicitud;
    private Prestamo prestamo;
    private PrestamoExitosoDTO prestamoResultado;
    private PrestamoExitosoDTO prestamoExitosoDTO;
    private PrestamoDTO prestamoDTO;
    
    @BeforeEach
    void setUp() {
        // Configurar datos de prueba
        prestamoRequest = new PrestamoRequest();
        prestamoRequest.setIsbn("BRRRR0001");
        prestamoRequest.setIdentificacionUsuario("1234567890");
        prestamoRequest.setTipoUsuario(UserType.AFILIADO.getId());
        
        prestamoSolicitud = new PrestamoRequest();
        prestamoSolicitud.setIsbn("BRRRR0001");
        prestamoSolicitud.setIdentificacionUsuario("1234567890");
        prestamoSolicitud.setTipoUsuario(UserType.AFILIADO.getId());
        
        prestamo = new Prestamo();
        prestamo.setId(1L);
        prestamo.setIsbn("BRRRR0001");
        prestamo.setIdentificacionUsuario("1234567890");
        prestamo.setTipoUsuario(UserType.AFILIADO.getId());
        prestamo.setFechaMaximaDevolucion(LocalDateTime.now().plusDays(10));
        
        prestamoResultado = new PrestamoExitosoDTO();
        prestamoResultado.setId(1L);
        prestamoResultado.setFechaMaximaDevolucion(LocalDateTime.now().plusDays(10));
        
        prestamoExitosoDTO = new PrestamoExitosoDTO();
        prestamoExitosoDTO.setId(1L);
        prestamoExitosoDTO.setFechaMaximaDevolucion(LocalDateTime.now().plusDays(10));
        
        prestamoDTO = new PrestamoDTO();
        prestamoDTO.setId(1L);
        prestamoDTO.setIsbn("BRRRR0001");
        prestamoDTO.setIdentificacionUsuario("1234567890");
        prestamoDTO.setTipoUsuario(UserType.AFILIADO.getId());
        prestamoDTO.setFechaMaximaDevolucion(LocalDateTime.now().plusDays(10));
    }
    
    @Test
    @DisplayName("deberia crear un préstamo correctamente")
    void crearPrestamoTest() {
        // Arrange
        when(prestamoMapper.toPrestamo(any(PrestamoRequest.class))).thenReturn(prestamo);
        when(prestamoDomainService.crearPrestamo(any(Prestamo.class))).thenReturn(prestamo);
        when(prestamoMapper.toPrestamoExitosoDTO(any(Prestamo.class))).thenReturn(prestamoExitosoDTO);
        
        // Act
        PrestamoExitosoDTO resultado = prestamoAppService.crearPrestamo(prestamoRequest);
        
        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        
        // Verificar que se llamaron los métodos correctos
        verify(prestamoMapper).toPrestamo(prestamoRequest);
        verify(prestamoDomainService).crearPrestamo(prestamo);
        verify(prestamoMapper).toPrestamoExitosoDTO(prestamo);
    }
    
    @Test
    @DisplayName("deberia obtener un préstamo por ID correctamente")
    void obtenerPrestamoTest() {
        // Arrange
        when(prestamoDomainService.obtenerPrestamo(anyLong())).thenReturn(prestamo);
        when(prestamoMapper.toDto(any(Prestamo.class))).thenReturn(prestamoDTO);
        
        // Act
        PrestamoDTO resultado = prestamoAppService.getById(1L);
        
        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getIsbn()).isEqualTo("BRRRR0001");
        assertThat(resultado.getIdentificacionUsuario()).isEqualTo("1234567890");
        assertThat(resultado.getTipoUsuario()).isEqualTo(UserType.AFILIADO.getId());
        
        // Verificar que se llamaron los métodos correctos
        verify(prestamoDomainService).obtenerPrestamo(1L);
        verify(prestamoMapper).toDto(prestamo);
    }
}
