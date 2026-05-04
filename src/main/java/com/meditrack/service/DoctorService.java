package com.meditrack.service;

import com.meditrack.model.Doctor;
import com.meditrack.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    //view all
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    //add new
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    //update by id
    public Doctor updateDoctor(Long id, Doctor details) {
    	Doctor doctor=doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("CloudVendor not found !!"));
    	doctor.setName(details.getName());
    	doctor.setSpecialization(details.getSpecialization());
    	doctor.setContact(details.getContact());
    	
    	return doctorRepository.save(doctor);
    }
    
    //view by id
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    //delete by id
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}