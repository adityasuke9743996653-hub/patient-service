package com.example.patient_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.patient_service.entity.Patient;
import com.example.patient_service.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    // Add patient
    public Patient addPatient(Patient patient) {
        return repository.save(patient);
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    // Get patient by ID
    public Patient getPatientById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update patient
    public Patient updatePatient(Long id, Patient patientDetails) {
        Patient existingPatient = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        existingPatient.setName(patientDetails.getName());
        existingPatient.setAge(patientDetails.getAge());
        existingPatient.setGender(patientDetails.getGender());
        existingPatient.setContactNumber(patientDetails.getContactNumber());
        existingPatient.setEmailId(patientDetails.getEmailId());
        // update other fields if present in Patient entity

        return repository.save(existingPatient);
    }

    // Delete patient
    public void deletePatient(Long id) {
        Patient existingPatient = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        repository.delete(existingPatient);
    }
}
