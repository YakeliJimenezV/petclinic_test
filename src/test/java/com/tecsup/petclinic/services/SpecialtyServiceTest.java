package com.tecsup.petclinic.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * @author Grupo3 - Integrante A
 * Tests: CRUD básico de SpecialtyService
 *
 */
@SpringBootTest
@Slf4j
public class SpecialtyServiceTest {
    @Autowired
    private SpecialtyService specialtyService;

    /**
     * Test: crear una especialidad nueva
     */
    @Test
    public void testCreateSpecialty() {

        String SPECIALTY_NAME  = "oncology";
        String SPECIALTY_OFFICE = "BuildingA";
        int H_OPEN  = 8;
        int H_CLOSE = 17;

        SpecialtyDTO specialtyDTO = SpecialtyDTO.builder()
                .name(SPECIALTY_NAME)
                .office(SPECIALTY_OFFICE)
                .hOpen(H_OPEN)
                .hClose(H_CLOSE)
                .build();

        SpecialtyDTO newSpecialtyDTO = this.specialtyService.create(specialtyDTO);

        log.info("SPECIALTY CREATED: " + newSpecialtyDTO.toString());

        assertNotNull(newSpecialtyDTO.getId());
        assertEquals(SPECIALTY_NAME,   newSpecialtyDTO.getName());
        assertEquals(SPECIALTY_OFFICE, newSpecialtyDTO.getOffice());
        assertEquals(H_OPEN,           newSpecialtyDTO.getHOpen());
        assertEquals(H_CLOSE,          newSpecialtyDTO.getHClose());
    }

    /**
     * Test: actualizar una especialidad existente
     */
    @Test
    public void testUpdateSpecialty() {

        String SPECIALTY_NAME   = "cardiology";
        String SPECIALTY_OFFICE = "BuildingB";
        int H_OPEN  = 9;
        int H_CLOSE = 18;

        String UP_NAME   = "cardiology updated";
        String UP_OFFICE = "BuildingC";
        int UP_H_OPEN  = 10;
        int UP_H_CLOSE = 20;

        // ------------ Create ---------------

        SpecialtyDTO specialtyDTO = SpecialtyDTO.builder()
                .name(SPECIALTY_NAME)
                .office(SPECIALTY_OFFICE)
                .hOpen(H_OPEN)
                .hClose(H_CLOSE)
                .build();

        log.info(">" + specialtyDTO);
        SpecialtyDTO specialtyDTOCreated = this.specialtyService.create(specialtyDTO);
        log.info(">>" + specialtyDTOCreated);

        // ------------ Update ---------------

        specialtyDTOCreated.setName(UP_NAME);
        specialtyDTOCreated.setOffice(UP_OFFICE);
        specialtyDTOCreated.setHOpen(UP_H_OPEN);
        specialtyDTOCreated.setHClose(UP_H_CLOSE);

        SpecialtyDTO updatedSpecialtyDTO = this.specialtyService.update(specialtyDTOCreated);
        log.info(">>>>" + updatedSpecialtyDTO);

        assertEquals(UP_NAME,   updatedSpecialtyDTO.getName());
        assertEquals(UP_OFFICE, updatedSpecialtyDTO.getOffice());
        assertEquals(UP_H_OPEN,  updatedSpecialtyDTO.getHOpen());
        assertEquals(UP_H_CLOSE, updatedSpecialtyDTO.getHClose());
    }

    /**
     * Test: buscar especialidad por ID existente
     */
    @Test
    public void testFindSpecialtyById() {

        final String NAME_EXPECTED = "radiology";

        Integer ID = 1;

        SpecialtyDTO specialty = null;

        try {
            specialty = this.specialtyService.findById(ID);
        } catch (SpecialtyNotFoundException e) {
            fail(e.getMessage());
        }

        log.info("" + specialty);
        assertEquals(NAME_EXPECTED, specialty.getName());
    }

    @Test
    public void testFindByOffice() {

        String OFFICE = "Maryland";

        List<SpecialtyDTO> specialties = this.specialtyService.findByOffice(OFFICE);

        log.info("Resultado: " + specialties);

        assertEquals(1, specialties.size());
        assertEquals("surgery", specialties.get(0).getName());
    }

    @Test
    public void testFindByName() {

        String NAME = "dentistry";

        List<SpecialtyDTO> specialties = this.specialtyService.findByName(NAME);

        log.info("Resultado: " + specialties);

        assertEquals(1, specialties.size());
    }
// B
    @Test
    public void testDeleteSpecialty() {

        // FASE 1: Crear
        SpecialtyDTO specialtyDTO = SpecialtyDTO.builder()
                .name("dermatology")
                .office("BuildingD")
                .hOpen(7)
                .hClose(15)
                .build();

        SpecialtyDTO created = this.specialtyService.create(specialtyDTO);
        log.info("Especialidad creada: " + created);

        // FASE 2: Eliminar
        try {
            this.specialtyService.delete(created.getId());
        } catch (SpecialtyNotFoundException e) {
            fail(e.getMessage());
        }

        // FASE 3: Verificar que ya no existe
        try {
            this.specialtyService.findById(created.getId());
            fail("Debio lanzar SpecialtyNotFoundException");
        } catch (SpecialtyNotFoundException e) {
            assertTrue(true);
        }
    }


    //@Autowired
   //	private OwnerService ownerService;

	/**
	 *
	 */
	/*
	@Test
	public void testFindOwnerById() {

		long ID = 1;
		String NAME = "Jaime";
		Owner owner = null;

		try {

			owner = ownerService.findById(ID);

		} catch (OwnertNotFoundException e) {
			fail(e.getMessage());
		}
		log.info("" + owner);

		assertEquals(NAME, owner.getName());

	}
	*/
}
