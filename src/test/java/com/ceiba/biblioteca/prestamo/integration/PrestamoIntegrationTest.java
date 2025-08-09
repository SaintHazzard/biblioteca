package com.ceiba.biblioteca.prestamo.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.ceiba.biblioteca.prestamo.application.services.PrestamoAppService;
import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.port.PrestamoRepository;
import com.ceiba.biblioteca.prestamo.domain.service.PrestamoDomainService;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoExitosoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoRequest;
import com.fasterxml.jackson.databind.ObjectMapper;


@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class PrestamoIntegrationTest {

    private static final int USUARIO_AFILIADO = 1;
    private static final int USUARIO_EMPLEADO = 2;
    private static final int USUARIO_INVITADO = 3;
    private static final int USUARIO_DESCONOCIDO = 5;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PrestamoAppService prestamoAppService;

    @Autowired
    private PrestamoDomainService prestamoDomainService;

    @Autowired
    private PrestamoRepository prestamoRepository;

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
    @DisplayName("deberia crear un préstamo para usuario afiliado y calcular fecha correcta")
    public void crearPrestamoAfiliadoTest() throws Exception {
        // Arrange
        PrestamoRequest request = new PrestamoRequest();
        request.setIsbn("BRRRR0001");
        request.setIdentificacionUsuario("1234567890");
        request.setTipoUsuario(USUARIO_AFILIADO);
        
        // Act & Assert - Prueba a nivel de API (controlador)
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders
                .post("/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.fechaMaximaDevolucion").exists())
                .andReturn();
        
        // Extraer el ID del préstamo creado
        PrestamoExitosoDTO responseDTO = objectMapper.readValue(
                result.getResponse().getContentAsString(), 
                PrestamoExitosoDTO.class);
        Long prestamoId = responseDTO.getId();
        
        // Assert - Verificar que el préstamo se guardó correctamente en la base de datos
        Prestamo prestamoDominio = prestamoDomainService.obtenerPrestamo(prestamoId);
        assertThat(prestamoDominio).isNotNull();
        assertThat(prestamoDominio.getIsbn()).isEqualTo("BRRRR0001");
        assertThat(prestamoDominio.getIdentificacionUsuario()).isEqualTo("1234567890");
        assertThat(prestamoDominio.getTipoUsuario()).isEqualTo(USUARIO_AFILIADO);
        
        // Calcular la fecha esperada (10 días hábiles para afiliados)
        LocalDate fechaEsperada = addDaysSkippingWeekends(LocalDate.now(), 10);
        LocalDate fechaActual = prestamoDominio.getFechaMaximaDevolucion().toLocalDate();
        assertThat(fechaActual).isEqualTo(fechaEsperada);
        
        // Verificar que el servicio de aplicación devuelve los datos correctos
        PrestamoDTO prestamoDTO = prestamoAppService.getById(prestamoId);
        assertThat(prestamoDTO).isNotNull();
        assertThat(prestamoDTO.getIsbn()).isEqualTo("BRRRR0001");
        
        // Verificar que el endpoint GET también funciona correctamente
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        mockMvc.perform(MockMvcRequestBuilders
                .get("/prestamo/" + prestamoId)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(prestamoId))
                .andExpect(jsonPath("$.fechaMaximaDevolucion", org.hamcrest.Matchers.is(fechaEsperada.format(formato))))
                .andExpect(jsonPath("$.isbn", org.hamcrest.Matchers.is("BRRRR0001")))
                .andExpect(jsonPath("$.identificacionUsuario", org.hamcrest.Matchers.is("1234567890")))
                .andExpect(jsonPath("$.tipoUsuario", org.hamcrest.Matchers.is(USUARIO_AFILIADO)));
    }
    
    @Test
    @DisplayName("deberia rechazar un segundo préstamo para usuario invitado")
    public void rechazarSegundoPrestamoInvitadoTest() throws Exception {
        // Arrange - Crear primer préstamo para usuario invitado
        PrestamoRequest primerPrestamo = new PrestamoRequest();
        primerPrestamo.setIsbn("BRRRR0002");
        primerPrestamo.setIdentificacionUsuario("9876543210");
        primerPrestamo.setTipoUsuario(USUARIO_INVITADO);
        
        // Act - Crear el primer préstamo (deberia ser exitoso)
        mockMvc.perform(MockMvcRequestBuilders
                .post("/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(primerPrestamo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists());
        
        // Intentar crear un segundo préstamo para el mismo usuario invitado
        PrestamoRequest segundoPrestamo = new PrestamoRequest();
        segundoPrestamo.setIsbn("BRRRR03");
        segundoPrestamo.setIdentificacionUsuario("9876543210");
        segundoPrestamo.setTipoUsuario(USUARIO_INVITADO);
        
        // Assert - Verificar que se rechaza el segundo préstamo
        mockMvc.perform(MockMvcRequestBuilders
                .post("/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(segundoPrestamo)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").exists());
    }
    
    @Test
    @DisplayName("deberia rechazar un préstamo con tipo de usuario inválido")
    public void rechazarPrestamoUsuarioInvalidoTest() throws Exception {
        // Arrange
        PrestamoRequest request = new PrestamoRequest();
        request.setIsbn("BRRRR0004");
        request.setIdentificacionUsuario("1122334455");
        request.setTipoUsuario(USUARIO_DESCONOCIDO);
        
        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders
                .post("/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").exists());
    }
}
