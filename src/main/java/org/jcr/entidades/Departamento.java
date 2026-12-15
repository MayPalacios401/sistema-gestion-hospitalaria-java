package org.jcr.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jcr.enums.EspecialidadMedica;

public class Departamento {

    private String nombre;
    private EspecialidadMedica especialidad;
    private Hospital hospital;
    private List<Medico> medicos;
    private List<Sala> salas;

    public Departamento(String nombre, EspecialidadMedica especialidad) {
        Validaciones.textoObligatorio(nombre, "Nombre de departamento obligatorio");
        Validaciones.noNulo(especialidad, "Especialidad obligatoria");

        this.nombre = nombre;
        this.especialidad = especialidad;
        this.medicos = new ArrayList<>();
        this.salas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital nuevoHospital) {
        if (this.hospital != nuevoHospital) {
            Hospital anterior = this.hospital;
            this.hospital = nuevoHospital;

            if (anterior != null) {
                anterior.removerDepartamento(this);
            }

            if (nuevoHospital != null
                    && !nuevoHospital.getDepartamentos().contains(this)) {
                nuevoHospital.agregarDepartamento(this);
            }
        }
    }

    public void agregarMedico(Medico medico) {
        if (medico == null) {
            return;
        }

        if (medico.getEspecialidad() != this.especialidad) {
            throw new IllegalArgumentException(
                    "La especialidad del médico no coincide con la del departamento");
        }

        if (!medicos.contains(medico)) {
            medicos.add(medico);
        }

        if (medico.getDepartamento() != this) {
            medico.setDepartamento(this);
        }
    }

    public void removerMedico(Medico medico) {
        if (medico != null && medicos.contains(medico)) {
            if (medico.getDepartamento() == this) {
                medico.setDepartamento(null);
            } else {
                medicos.remove(medico);
            }
        }
    }

    public Sala crearSala(String numero, String tipo) {
        Sala nuevaSala = new Sala(numero, tipo, this);
        salas.add(nuevaSala);
        return nuevaSala;
    }

    public List<Medico> getMedicos() {
        return Collections.unmodifiableList(medicos);
    }

    public List<Sala> getSalas() {
        return Collections.unmodifiableList(salas);
    }
}