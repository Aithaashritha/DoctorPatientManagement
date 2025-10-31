package com.example.clinic.service;

import org.springframework.stereotype.Service;
import com.example.clinic.entity.Patient;
import com.example.clinic.repository.PatientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    // Get patient by ID
    public Patient getPatientById(Long id) {
        Optional<Patient> patient = repo.findById(id);
        return patient.orElse(null);
    }

    // Add new patient
    public Patient savePatient(Patient patient) {
        return repo.save(patient);
    }

    // Update patient
    public Patient updatePatient(Long id, Patient updatedPatient) {
        return repo.findById(id).map(existingPatient -> {
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setAge(updatedPatient.getAge());
            existingPatient.setGender(updatedPatient.getGender());
            existingPatient.setEmail(updatedPatient.getEmail());
            existingPatient.setPhone(updatedPatient.getPhone());
            return repo.save(existingPatient);
        }).orElse(null);
    }

    // Delete patient
    public void deletePatient(Long id) {
        repo.deleteById(id);
    }
}
