package com.meditrack.service;

import com.meditrack.model.Patient;
import com.meditrack.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    //get all
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    //add or insert
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    //update
    public Patient updatePatient(Long id, Patient details) {
    	//Patient patient=patientRepository.findById(id).orElseThrow(()-> new RunTimeException("Patient not found !!"));
    	Patient patient=patientRepository.findById(id).orElseThrow(()-> new RuntimeException("CloudVendor not found !!"));
    	patient.setName(details.getName());
    	patient.setGender(details.getGender());
    	patient.setDateOfBirth(details.getDateOfBirth());
    	patient.setContact(details.getContact());
    	
    	return patientRepository.save(patient);
    }
    //get by id
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    //del
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}