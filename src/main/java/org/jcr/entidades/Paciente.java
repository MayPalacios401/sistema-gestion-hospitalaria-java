package org.jcr.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jcr.enums.TipoSangre;

public class Paciente extends Persona {
    private String telefono;
    private String direccion;
    private Hospital hospital;
    private HistoriaClinica historiaClinica;
    private List<Cita> citas;

    public Paciente(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String telefono, String direccion) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        Validaciones.textoObligatorio(telefono, "Teléfono obligatorio");
        Validaciones.textoObligatorio(direccion, "Dirección obligatoria");
        
        this.telefono = telefono;
        this.direccion = direccion;
        this.citas = new ArrayList<>();
        this.historiaClinica = new HistoriaClinica(this); // Composición
    }

    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public Hospital getHospital() { return hospital; }
    public HistoriaClinica getHistoriaClinica() { return historiaClinica; }

    public void setHospital(Hospital nuevoHospital) {
        if (this.hospital != nuevoHospital) {
            Hospital anterior = this.hospital;
            this.hospital = nuevoHospital;
            if (anterior != null) {
                anterior.removerPaciente(this); // Se borra del viejo
            }
            if (nuevoHospital != null && !nuevoHospital.getPacientes().contains(this)) {
                nuevoHospital.agregarPaciente(this); // Entra en el nuevo
            }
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
