package com.example.clinic.service;

import org.springframework.stereotype.Service;
import com.example.clinic.entity.Doctor;
import com.example.clinic.repository.DoctorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    // Get doctor by ID
    public Doctor getDoctorById(Long id) {
        Optional<Doctor> doctor = repo.findById(id);
        return doctor.orElse(null);
    }

    // Add a new doctor
    public Doctor saveDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    // Update doctor
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        return repo.findById(id).map(existingDoctor -> {
            existingDoctor.setName(updatedDoctor.getName());
            existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
            existingDoctor.setEmail(updatedDoctor.getEmail());
            existingDoctor.setPhone(updatedDoctor.getPhone());
            return repo.save(existingDoctor);
        }).orElse(null);
    }

    // Delete doctor
    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }
}
