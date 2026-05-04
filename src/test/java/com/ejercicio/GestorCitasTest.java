package com.ejercicio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorCitasTest {

    @Test
    void testCitaExitosa() {
        GestorCitas gestor = new GestorCitas();
        assertTrue(gestor.agendarCita("Daniela Tobar", "10:00 AM"));
    }

    @Test
    void testCitaDuplicada() {
        GestorCitas gestor = new GestorCitas();
        gestor.agendarCita("Paciente A", "08:00 AM");
        assertFalse(gestor.agendarCita("Paciente B", "08:00 AM"));
    }

    @Test
    void testPacienteInvalido() {
        GestorCitas gestor = new GestorCitas();
        assertFalse(gestor.agendarCita("", "09:00 AM"));
    }
}