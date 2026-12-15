package org.jcr.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sala {
    private String numero;
    private String tipo;
    private Departamento departamento;
    private List<Cita> citas;

    // Constructor package-private (sin modificador público) por composición
    Sala(String numero, String tipo, Departamento departamento) {
        Validaciones.textoObligatorio(numero, "Número de sala obligatorio");
        Validaciones.textoObligatorio(tipo, "Tipo de sala obligatorio");
        Validaciones.noNulo(departamento, "Departamento obligatorio");

        this.numero = numero;
        this.tipo = tipo;
        this.departamento = departamento;
        this.citas = new ArrayList<>();
    }

    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public Departamento getDepartamento() { return departamento; }

    public void addCita(Cita cita) {
        if (cita != null && !citas.contains(cita)) {
            citas.add(cita);
        }
    }

    public List<Cita> getCitas() { return Collections.unmodifiableList(citas); }
}

