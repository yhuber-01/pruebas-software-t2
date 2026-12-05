package pe.edu.cibertec;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    void test1_registroExitoso() {
        LocalDate fechaFutura = LocalDate.now().plusDays(1);

        String resultado = reservaService.registrarHabitacion("101", "Carlos", fechaFutura);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).guardar("101", "Carlos", fechaFutura);
    }

    @Test
    void test2_camposEnBlanco() {
        LocalDate fechaFutura = LocalDate.now().plusDays(1);

        String resultado = reservaService.registrarHabitacion("", "Carlos", fechaFutura);

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test3_habitacionInvalida() {
        LocalDate fechaFutura = LocalDate.now().plusDays(1);

        String resultado = reservaService.registrarHabitacion("401", "Carlos", fechaFutura);

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test4_nombreClienteInvalido() {
        LocalDate fechaFutura = LocalDate.now().plusDays(1);

        String resultado = reservaService.registrarHabitacion("101", "Ana", fechaFutura);

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(reservaRepository);
    }

    @Test
    void test5_fechaInvalida() {
        LocalDate fechaHoy = LocalDate.now();

        String resultado = reservaService.registrarHabitacion("101", "Carlos", fechaHoy);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(reservaRepository);
    }
}
