package com.example.clinic.service;

import org.springframework.stereotype.Service;
import com.example.clinic.entity.Appointment;
import com.example.clinic.repository.AppointmentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    // Get appointment by ID
    public Optional<Appointment> getAppointmentById(Long id) {
        return repo.findById(id);
    }

    // Add new appointment
    public Appointment addAppointment(Appointment appointment) {
        return repo.save(appointment);
    }

    // Update appointment
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        return repo.findById(id).map(existingAppointment -> {
            existingAppointment.setAppointmentDate(updatedAppointment.getAppointmentDate());
            existingAppointment.setDescription(updatedAppointment.getDescription());
            existingAppointment.setDoctor(updatedAppointment.getDoctor());
            existingAppointment.setPatient(updatedAppointment.getPatient());
            return repo.save(existingAppointment);
        }).orElse(null);
    }

    // Delete appointment
    public boolean deleteAppointment(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
