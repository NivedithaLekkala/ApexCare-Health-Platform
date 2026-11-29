
package com.apexcare.patient;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BasicApplicationTest {

    @Mock
    private PatientRepository repo;

    @InjectMocks
    private PatientController controller;

    @Test
    void testGetAllPatients() {
        Patient patient = new Patient(
            "Ravi", 25, "ravi@gmail.com", "9876543210", "Fever"
        );

        when(repo.findAll()).thenReturn(List.of(patient));

        List<Patient> result = controller.getAll();

        assertEquals(1, result.size());
        assertEquals("Ravi", result.get(0).getName());
    }

    @Test
    void testGetPatientById() {
        Patient patient = new Patient(
            "Ravi", 25, "ravi@gmail.com", "9876543210", "Fever"
        );

        when(repo.findById(1L)).thenReturn(Optional.of(patient));

        Patient result = controller.getById(1L);

        assertNotNull(result);
        assertEquals("Ravi", result.getName());
    }

    @Test
    void testCreatePatient() {
        Patient patient = new Patient(
            "Ravi", 25, "ravi@gmail.com", "9876543210", "Fever"
        );

        when(repo.save(patient)).thenReturn(patient);

        Patient result = controller.create(patient);

        assertEquals("Ravi", result.getName());
        verify(repo, times(1)).save(patient);
    }

    @Test
    void testUpdatePatient() {
        Patient existing = new Patient(
            "Ravi", 25, "ravi@gmail.com", "9876543210", "Fever"
        );

        Patient updated = new Patient(
            "Kiran", 26, "kiran@gmail.com", "9123456780", "Cold"
        );

        when(repo.findById(1L)).thenReturn(Optional.of(existing));

        when(repo.save(any(Patient.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Patient result = controller.update(1L, updated);

        assertEquals("Kiran", result.getName());
        assertEquals(26, result.getAge());
        assertEquals("kiran@gmail.com", result.getEmail());
        assertEquals("Cold", result.getDisease());
    }

    @Test
    void testDeletePatient() {
        controller.delete(1L);

        verify(repo, times(1)).deleteById(1L);
    }
}
