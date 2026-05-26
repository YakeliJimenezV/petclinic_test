package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exceptions.InvalidScheduleException;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import com.tecsup.petclinic.mappers.SpecialtyMapper;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author Grupo3 - Integrante A (modificado por Integrante C)
 */
@Service
@Slf4j
public class SpecialtyServiceImpl implements SpecialtyService {

    SpecialtyRepository specialtyRepository;
    SpecialtyMapper specialtyMapper;

    public SpecialtyServiceImpl(SpecialtyRepository specialtyRepository,
                                SpecialtyMapper specialtyMapper) {
        this.specialtyRepository = specialtyRepository;
        this.specialtyMapper = specialtyMapper;
    }

    // ← NUEVO: validación que tú agregas
    private void validateSchedule(SpecialtyDTO dto) throws InvalidScheduleException {
        int open  = dto.getHOpen();
        int close = dto.getHClose();

        if (open < 0 || open > 23 || close < 0 || close > 23) {
            throw new InvalidScheduleException(
                    "Las horas deben estar entre 0 y 23. " +
                            "Recibido: h_open=" + open + ", h_close=" + close);
        }
        if (open >= close) {
            throw new InvalidScheduleException(
                    "h_open debe ser menor que h_close. " +
                            "Recibido: h_open=" + open + ", h_close=" + close);
        }
    }


    //valida horario
    @Override
    public SpecialtyDTO create(SpecialtyDTO specialtyDTO) throws InvalidScheduleException {
        validateSchedule(specialtyDTO); // ← NUEVO
        Specialty newSpecialty = specialtyRepository.save(
                specialtyMapper.mapToEntity(specialtyDTO));
        return specialtyMapper.mapToDto(newSpecialty);
    }

    @Override
    public SpecialtyDTO update(SpecialtyDTO specialtyDTO) throws InvalidScheduleException {
        validateSchedule(specialtyDTO); // ← NUEVO
        Specialty newSpecialty = specialtyRepository.save(
                specialtyMapper.mapToEntity(specialtyDTO));
        return specialtyMapper.mapToDto(newSpecialty);
    }

    ////busca si existe,si no existe → error, si existe → elimina
    @Override
    public void delete(Integer id) throws SpecialtyNotFoundException {
        SpecialtyDTO specialty = findById(id);
        specialtyRepository.delete(specialtyMapper.mapToEntity(specialty));
    }

    @Override
    public SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException {
        Optional<Specialty> specialty = specialtyRepository.findById(id);
        if (!specialty.isPresent())
            throw new SpecialtyNotFoundException("Record not found...!");
        return specialtyMapper.mapToDto(specialty.get());
    }

    @Override
    public List<SpecialtyDTO> findByName(String name) {
        List<Specialty> specialties = specialtyRepository.findByName(name);
        specialties.forEach(specialty -> log.info("" + specialty));
        return specialties.stream()
                .map(specialtyMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SpecialtyDTO> findByOffice(String office) {
        List<Specialty> specialties = specialtyRepository.findByOffice(office);
        specialties.forEach(specialty -> log.info("" + specialty));
        return specialties.stream()
                .map(specialtyMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SpecialtyDTO> findAll() {
        return specialtyRepository.findAll()
                .stream()
                .map(specialtyMapper::mapToDto)
                .collect(Collectors.toList());
    }
}