package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.exception.InvalidDoctorException;
import com.cdgn.exception.InvalidPatientException;
import com.cdgn.model.Doctor;
import com.cdgn.model.Patient;
import com.cdgn.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository patientRepo;

	public Patient savePatient(Patient patient) {
		return patientRepo.save(patient);
	}

	public Patient findById(Integer id) {
		return patientRepo.findById(id).orElseThrow(()-> new InvalidPatientException("Invalid Patient..."));
	}

	public List<Patient> findAll() {
		return patientRepo.findAll();
	}

	public Patient updateById(Patient patient, Integer id) {
		Patient patient1 = patientRepo.findById(id).orElseThrow(()->new InvalidPatientException("Patient not Found"));
		patient1.setName(patient.getName());
		patient1.setAge(patient.getAge());
		patient1.setGender(patient.getGender());
		patient1.setDisease(patient.getDisease());
		patient1.setMobileno(patient.getMobileno());
		patient1.setFee(patient.getFee());
		patientRepo.save(patient1);
		return patient1;
	}

	public void deletePatient(Integer id) {
		Patient patient = patientRepo.findById(id).orElseThrow(()->new InvalidPatientException("Patient not Found..."));
		patientRepo.deleteById(id);
		
	}
	

}
