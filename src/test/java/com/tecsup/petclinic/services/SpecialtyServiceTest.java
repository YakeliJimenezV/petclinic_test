package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.exceptions.InvalidScheduleException;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Grupo 3 — Integrante C
 * Pruebas de validaciones y errores para SpecialtyService
 */
@SpringBootTest
@Slf4j
public class SpecialtyServiceTest {

    @Autowired
    private SpecialtyService specialtyService;

    /**
     * Buscar un ID inexistente debe lanzar SpecialtyNotFoundException.
     */
    @Test
    public void testFindSpecialtyById_NotFound() {
        Integer ID_INEXISTENTE = 9999;

        assertThrows(SpecialtyNotFoundException.class, () -> {
            specialtyService.findById(ID_INEXISTENTE);
        });
    }

    /**
     * Crear con h_open >= h_close debe lanzar InvalidScheduleException.
     */
    @Test
    public void testCreateSpecialty_InvalidSchedule() {

        // caso 1: h_open == h_close (igual no es válido)
        SpecialtyDTO igual = SpecialtyDTO.builder()
                .name("dermatology")
                .office("Block-D")
                .hOpen(10)
                .hClose(10)
                .build();

        assertThrows(InvalidScheduleException.class, () -> {
            specialtyService.create(igual);
        });

        // caso 2: h_open > h_close (invertido)
        SpecialtyDTO invertido = SpecialtyDTO.builder()
                .name("dermatology")
                .office("Block-D")
                .hOpen(18)
                .hClose(8)
                .build();

        assertThrows(InvalidScheduleException.class, () -> {
            specialtyService.create(invertido);
        });
    }

    /**
     * Crear con horas fuera del rango 0-23 debe lanzar InvalidScheduleException.
     */
    @Test
    public void testCreateSpecialty_InvalidHourRange() {

        // caso 1: h_open negativo
        SpecialtyDTO horaAbiertaNegativa = SpecialtyDTO.builder()
                .name("neurology")
                .office("Block-E")
                .hOpen(-1)
                .hClose(10)
                .build();

        assertThrows(InvalidScheduleException.class, () -> {
            specialtyService.create(horaAbiertaNegativa);
        });

        // caso 2: h_close mayor a 23
        SpecialtyDTO horaCierreMuyAlta = SpecialtyDTO.builder()
                .name("neurology")
                .office("Block-E")
                .hOpen(8)
                .hClose(25)
                .build();

        assertThrows(InvalidScheduleException.class, () -> {
            specialtyService.create(horaCierreMuyAlta);
        });
    }
}