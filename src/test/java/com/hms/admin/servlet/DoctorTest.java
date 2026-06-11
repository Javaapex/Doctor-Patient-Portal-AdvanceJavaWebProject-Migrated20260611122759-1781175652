package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorTest {

    @Mock
    private Doctor doctor;

    @InjectMocks
    private Doctor doctorInstance;

    @BeforeEach
    public void setup() {
        doctorInstance = new Doctor();
    }

    @Test
    public void testConstructor_NoArgs_ThrowsException() {
        assertThrows(NullPointerException.class, () -> new Doctor());
    }

    @Test
    public void testConstructor_AllArgs_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("John Doe", doctor.getFullName());
        assertEquals("1990-01-01", doctor.getDateOfBirth());
        assertEquals("MD", doctor.getQualification());
        assertEquals("Cardiologist", doctor.getSpecialist());
        assertEquals("john.doe@example.com", doctor.getEmail());
        assertEquals("1234567890", doctor.getPhone());
        assertEquals("password123", doctor.getPassword());
    }

    @Test
    public void testConstructor_IdArgs_Valid() {
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(1, doctor.getId());
        assertEquals("John Doe", doctor.getFullName());
        assertEquals("1990-01-01", doctor.getDateOfBirth());
        assertEquals("MD", doctor.getQualification());
        assertEquals("Cardiologist", doctor.getSpecialist());
        assertEquals("john.doe@example.com", doctor.getEmail());
        assertEquals("1234567890", doctor.getPhone());
        assertEquals("password123", doctor.getPassword());
    }

    @Test
    public void testGetId_Valid() {
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(1, doctor.getId());
    }

    @Test
    public void testSetId_Valid() {
        Doctor doctor = new Doctor();
        doctor.setId(1);
        assertEquals(1, doctor.getId());
    }

    @Test
    public void testGetFullName_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("John Doe", doctor.getFullName());
    }

    @Test
    public void testSetFullName_Valid() {
        Doctor doctor = new Doctor();
        doctor.setFullName("John Doe");
        assertEquals("John Doe", doctor.getFullName());
    }

    @Test
    public void testGetDateOfBirth_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("1990-01-01", doctor.getDateOfBirth());
    }

    @Test
    public void testSetDateOfBirth_Valid() {
        Doctor doctor = new Doctor();
        doctor.setDateOfBirth("1990-01-01");
        assertEquals("1990-01-01", doctor.getDateOfBirth());
    }

    @Test
    public void testGetQualification_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("MD", doctor.getQualification());
    }

    @Test
    public void testSetQualification_Valid() {
        Doctor doctor = new Doctor();
        doctor.setQualification("MD");
        assertEquals("MD", doctor.getQualification());
    }

    @Test
    public void testGetSpecialist_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("Cardiologist", doctor.getSpecialist());
    }

    @Test
    public void testSetSpecialist_Valid() {
        Doctor doctor = new Doctor();
        doctor.setSpecialist("Cardiologist");
        assertEquals("Cardiologist", doctor.getSpecialist());
    }

    @Test
    public void testGetEmail_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("john.doe@example.com", doctor.getEmail());
    }

    @Test
    public void testSetEmail_Valid() {
        Doctor doctor = new Doctor();
        doctor.setEmail("john.doe@example.com");
        assertEquals("john.doe@example.com", doctor.getEmail());
    }

    @Test
    public void testGetPhone_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("1234567890", doctor.getPhone());
    }

    @Test
    public void testSetPhone_Valid() {
        Doctor doctor = new Doctor();
        doctor.setPhone("1234567890");
        assertEquals("1234567890", doctor.getPhone());
    }

    @Test
    public void testGetPassword_Valid() {
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals("password123", doctor.getPassword());
    }

    @Test
    public void testSetPassword_Valid() {
        Doctor doctor = new Doctor();
        doctor.setPassword("password123");
        assertEquals("password123", doctor.getPassword());
    }
}