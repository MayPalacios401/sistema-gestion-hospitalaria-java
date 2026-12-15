package org.jcr.servicios;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.jcr.entidades.Cita;
import org.jcr.entidades.Medico;
import org.jcr.entidades.Paciente;
import org.jcr.entidades.Sala;
import org.jcr.excepciones.CitaException;

public class CitaManager implements CitaService {

    private static final int HORAS_ENTRE_CITAS = 2;

    private ArrayList<Cita> citas;

    public CitaManager() {
        this.citas = new ArrayList<>();
    }

    @Override
    public Cita programarCita(Paciente paciente, Medico medico, Sala sala,
            LocalDateTime fechaHora, double costo) throws CitaException {

        // Validar los datos obligatorios.
        if (paciente == null) {
            throw new CitaException("El paciente no puede ser nulo");
        }
        if (medico == null) {
            throw new CitaException("El médico no puede ser nulo");
        }
        if (sala == null) {
            throw new CitaException("La sala no puede ser nula");
        }
        if (fechaHora == null) {
            throw new CitaException("La fecha y hora no pueden ser nulas");
        }
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new CitaException("La fecha y hora de la cita ya pasaron");
        }
        if (costo <= 0) {
            throw new CitaException("El costo debe ser mayor a cero");
        }

        // Verificar que la especialidad del médico corresponda a la sala.
        if (medico.getEspecialidad() != sala.getDepartamento().getEspecialidad()) {
            throw new CitaException(
                    "La especialidad del médico no coincide con la del departamento de la sala");
        }

        // La separación mínima se calcula usando la constante definida para el sistema.
        Duration separacionMinima = Duration.ofHours(HORAS_ENTRE_CITAS);

        // Comprobar la disponibilidad del médico y de la sala en ambas direcciones.
        for (Cita citaExistente : citas) {
            Duration diferencia = Duration.between(citaExistente.getFechaHora(), fechaHora).abs();

            if (diferencia.compareTo(separacionMinima) < 0) {
                if (citaExistente.getMedico() == medico) {
                    throw new CitaException(
                            "El médico ya tiene una cita programada en ese rango horario");
                }
                if (citaExistente.getSala() == sala) {
                    throw new CitaException(
                            "La sala ya está ocupada en ese rango horario");
                }
            }
        }

        // Registrar la cita solamente cuando todas las validaciones fueron superadas.
        Cita nuevaCita = new Cita(paciente, medico, sala, fechaHora, costo);
        citas.add(nuevaCita);
        paciente.addCita(nuevaCita);
        medico.addCita(nuevaCita);
        sala.addCita(nuevaCita);

        return nuevaCita;
    }

    @Override
    public List<Cita> getCitasPorPaciente(Paciente paciente) {
        List<Cita> citasFiltradas = new ArrayList<>();

        for (Cita cita : citas) {
            if (cita.getPaciente() == paciente) {
                citasFiltradas.add(cita);
            }
        }

        return citasFiltradas;
    }

    @Override
    public List<Cita> getCitasPorMedico(Medico medico) {
        List<Cita> citasFiltradas = new ArrayList<>();

        for (Cita cita : citas) {
            if (cita.getMedico() == medico) {
                citasFiltradas.add(cita);
            }
        }

        return citasFiltradas;
    }

    @Override
    public List<Cita> getCitasPorSala(Sala sala) {
        List<Cita> citasFiltradas = new ArrayList<>();

        for (Cita cita : citas) {
            if (cita.getSala() == sala) {
                citasFiltradas.add(cita);
            }
        }

        return citasFiltradas;
    }
}
