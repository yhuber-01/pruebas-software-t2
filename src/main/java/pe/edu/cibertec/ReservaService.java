package pe.edu.cibertec;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        if (!nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }
        reservaRepository.guardar(numeroHabitacion, nombreCliente, fechaReserva);
        return "El registro ha sido exitoso";
    }
}
