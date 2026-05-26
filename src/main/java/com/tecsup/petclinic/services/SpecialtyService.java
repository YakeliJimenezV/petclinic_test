package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.exceptions.InvalidScheduleException;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;

import java.util.List;

/**
 * @author Grupo3 - Integrante A (modificado por Integrante C)
 */
public interface SpecialtyService {

    //Crea una nueva especialidad en el sistema.
    SpecialtyDTO create(SpecialtyDTO specialtyDTO) throws InvalidScheduleException;
    // Actualiza una especialidad existente.
    SpecialtyDTO update(SpecialtyDTO specialtyDTO) throws InvalidScheduleException;
    //Elimina una especialidad según su ID.
    void delete(Integer id) throws SpecialtyNotFoundException;
    // Busca
    SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException;

    List<SpecialtyDTO> findByName(String name);

    List<SpecialtyDTO> findByOffice(String office);

    List<SpecialtyDTO> findAll();
}