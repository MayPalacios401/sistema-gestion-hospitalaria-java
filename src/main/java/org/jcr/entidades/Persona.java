package org.jcr.entidades;

import java.time.LocalDate;
import java.time.Period;
import org.jcr.enums.TipoSangre;

public abstract class Persona {
    private String nombre;
    private String apellido;
    private String dni;
    private LocalDate fechaNacimiento;
    private TipoSangre tipoSangre;

    public Persona(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre) {
        Validaciones.textoObligatorio(nombre, "Nombre inválido");
        Validaciones.textoObligatorio(apellido, "Apellido inválido");
        validarDni(dni);
        Validaciones.noNulo(fechaNacimiento, "Fecha de nacimiento nula");
        Validaciones.noNulo(tipoSangre, "Tipo de sangre nulo");

        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = tipoSangre;
    }

    private void validarDni(String dni) {
        if (dni == null || (dni.length() != 7 && dni.length() != 8)) {
            throw new IllegalArgumentException("DNI debe tener 7 u 8 caracteres");
        }
        if (!Validaciones.sonDigitos(dni)) {
            throw new IllegalArgumentException("DNI debe contener solo dígitos");
        }
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public TipoSangre getTipoSangre() { return tipoSangre; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int getEdad() {
        if (this.fechaNacimiento == null) return 0;
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

}

