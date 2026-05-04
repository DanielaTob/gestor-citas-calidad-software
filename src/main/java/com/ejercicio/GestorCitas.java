package com.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class GestorCitas {
    private List<String> citasOcupadas = new ArrayList<>();

    public boolean agendarCita(String paciente, String hora) {
        // Validación básica
        if (paciente == null || paciente.trim().isEmpty()) {
            return false;
        }

        // Validación de duplicados
        if (citasOcupadas.contains(hora)) {
            return false;
        }

        citasOcupadas.add(hora);
        return true;
    }
}
