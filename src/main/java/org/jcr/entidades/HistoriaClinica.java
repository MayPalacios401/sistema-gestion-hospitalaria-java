package org.jcr.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoriaClinica {
    private String numeroHistoria;
    private Paciente paciente;
    private List<String> diagnosticos;
    private List<String> tratamientos;
    private List<String> alergias;

        HistoriaClinica(Paciente paciente) {
        Validaciones.noNulo(paciente, "Paciente obligatorio");
        this.paciente = paciente;
        this.diagnosticos = new ArrayList<>();
        this.tratamientos = new ArrayList<>();
        this.alergias = new ArrayList<>();
        this.numeroHistoria = "HC-" + paciente.getDni() + "-" + LocalDate.now().getYear();
    }


    public String getNumeroHistoria() { return numeroHistoria; }
    public Paciente getPaciente() { return paciente; }

    public void agregarDiagnostico(String d) {
        if (d != null && !d.trim().isEmpty()) diagnosticos.add(d);
    }

    public void agregarTratamiento(String t) {
        if (t != null && !t.trim().isEmpty()) tratamientos.add(t);
    }

    public void agregarAlergia(String a) {
        if (a != null && !a.trim().isEmpty()) alergias.add(a);
    }

    // Encapsulamos las listas para que no puedan modificarse desde el exterior
    public List<String> getDiagnosticos() { return Collections.unmodifiableList(diagnosticos); }
    public List<String> getTratamientos() { return Collections.unmodifiableList(tratamientos); }
    public List<String> getAlergias() { return Collections.unmodifiableList(alergias); }
}

