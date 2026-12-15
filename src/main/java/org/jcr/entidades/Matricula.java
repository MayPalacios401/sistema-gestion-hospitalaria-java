package org.jcr.entidades;

public class Matricula {
    private String numero;

    public Matricula(String numero) {
        Validaciones.textoObligatorio(numero, "La matrícula es obligatoria");
        if (!numero.startsWith("MP-")) {
            throw new IllegalArgumentException("La matrícula debe comenzar con MP-");
        }
        
        // Validamos la cantidad de caracteres y que sean dígitos después del "MP-"
        String parteNumerica = numero.substring(3);
        if (parteNumerica.length() < 4 || parteNumerica.length() > 6) {
            throw new IllegalArgumentException("La matrícula debe tener entre 4 y 6 dígitos después del prefijo");
        }
        
        if (!Validaciones.sonDigitos(parteNumerica)) {
            throw new IllegalArgumentException("La matrícula debe contener solo dígitos después del prefijo");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }
}
