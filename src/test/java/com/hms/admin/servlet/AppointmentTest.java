package com.hms.admin.servlet;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Date;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    public void setup() {
        appointment = new Appointment();
    }

    @Test
    public void testDefaultConstructor() {
        assertEquals(0, appointment.getId());
        assertEquals(0, appointment.getUserId());
        assertEquals(null, appointment.getFullName());
        assertEquals(null, appointment.getGender());
        assertEquals(null, appointment.getAge());
        assertEquals(null, appointment.getAppointmentDate());
        assertEquals(null, appointment.getEmail());
        assertEquals(null, appointment.getPhone());
        assertEquals(null, appointment.getDiseases());
        assertEquals(0, appointment.getDoctorId());
        assertEquals(null, appointment.getAddress());
        assertEquals(null, appointment.getStatus());
    }

    @Test
    public void testAllArgsConstructor() {
        Appointment appointment = new Appointment(1, 1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease1,Disease2", 1, "Address1", "Status1");
        assertEquals(1, appointment.getId());
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease1,Disease2", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address1", appointment.getAddress());
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testPartialAllArgsConstructor() {
        Appointment appointment = new Appointment(1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease1,Disease2", 1, "Address1", "Status1");
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease1,Disease2", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address1", appointment.getAddress());
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testGetters() {
        Appointment appointment = new Appointment(1, 1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease1,Disease2", 1, "Address1", "Status1");
        assertEquals(1, appointment.getId());
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease1,Disease2", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address1", appointment.getAddress());
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testSetters() {
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("30");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease1,Disease2");
        appointment.setDoctorId(1);
        appointment.setAddress("Address1");
        appointment.setStatus("Status1");
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease1,Disease2", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address1", appointment.getAddress());
        assertEquals("Status1", appointment.getStatus());
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> new Appointment(null, 1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease1,Disease2", 1, "Address1", "Status1"));
    }
}