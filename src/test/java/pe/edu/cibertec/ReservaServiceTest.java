package pe.edu.cibertec;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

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
}
