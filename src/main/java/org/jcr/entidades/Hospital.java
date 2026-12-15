package org.jcr.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hospital {
    private String nombre;
    private String direccion;
    private String telefono;
    private List<Departamento> departamentos;
    private List<Paciente> pacientes;

    public Hospital(String nombre, String direccion, String telefono) {
        Validaciones.textoObligatorio(nombre, "Nombre de hospital obligatorio");
        Validaciones.textoObligatorio(direccion, "Dirección obligatoria");
        Validaciones.textoObligatorio(telefono, "Teléfono obligatorio");

        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.departamentos = new ArrayList<>();
        this.pacientes = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    public void agregarDepartamento(Departamento d) {
        if (d != null && !departamentos.contains(d)) {
            departamentos.add(d);
            d.setHospital(this);
        }
    }

    public void removerDepartamento(Departamento d) {
        if (d != null && departamentos.contains(d)) {
            if (d.getHospital() == this) {
                d.setHospital(null);
            } else {
                departamentos.remove(d);
            }
        }
    }

    public void agregarPaciente(Paciente p) {
        if (p != null && !pacientes.contains(p)) {
            pacientes.add(p);
            p.setHospital(this);
        }
    }

    public void removerPaciente(Paciente p) {
        if (p != null && pacientes.contains(p)) {
            if (p.getHospital() == this) {
                p.setHospital(null);
            } else {
                pacientes.remove(p);
            }
        }
    }

    public List<Departamento> getDepartamentos() { return Collections.unmodifiableList(departamentos); }
    public List<Paciente> getPacientes() { return Collections.unmodifiableList(pacientes); }
}
