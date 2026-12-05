package pe.edu.cibertec;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        reservaRepository.guardar(numeroHabitacion, nombreCliente, fechaReserva);
        return "El registro ha sido exitoso";
    }
}
