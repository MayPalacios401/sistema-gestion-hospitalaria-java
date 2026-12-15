package org.jcr.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jcr.enums.EspecialidadMedica;
import org.jcr.enums.TipoSangre;

public class Medico extends Persona {

    private Matricula matricula;
    private EspecialidadMedica especialidad;
    private Departamento departamento;
    private List<Cita> citas;

    public Medico(String nombre, String apellido, String dni,
                  LocalDate fechaNacimiento, TipoSangre tipoSangre,
                  String numeroMatricula, EspecialidadMedica especialidad) {

        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);

        Validaciones.noNulo(especialidad, "Especialidad obligatoria");

        this.matricula = new Matricula(numeroMatricula);
        this.especialidad = especialidad;
        this.citas = new ArrayList<>();
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento nuevoDepartamento) {
        if (this.departamento == nuevoDepartamento) {
            return;
        }

        if (nuevoDepartamento != null
                && nuevoDepartamento.getEspecialidad() != this.especialidad) {
            throw new IllegalArgumentException(
                    "La especialidad del médico no coincide");
        }

        Departamento anterior = this.departamento;
        this.departamento = nuevoDepartamento;

        if (anterior != null) {
            anterior.removerMedico(this);
        }

        if (nuevoDepartamento != null
                && !nuevoDepartamento.getMedicos().contains(this)) {
            nuevoDepartamento.agregarMedico(this);
        }
    }

    public void addCita(Cita cita) {
        if (cita != null && !citas.contains(cita)) {
            citas.add(cita);
        }
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(citas);
    }
}