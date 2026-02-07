package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdgn.model.Doctor;
import com.cdgn.model.Patient;
import com.cdgn.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	private PatientService patientservice;
	
	@PostMapping
	public ResponseEntity<Patient> saveDoctor(@RequestBody Patient patient) {
		Patient patient1 = patientservice.savePatient(patient);
		return new ResponseEntity<Patient>(patient1,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Patient> findByPatient(@PathVariable Integer id)  {
		Patient patient = patientservice.findById(id);
		return new ResponseEntity<Patient>(patient,HttpStatus.FOUND);
	}
	
	@GetMapping
	public ResponseEntity<List<Patient>> findAllPatients() {
		List<Patient> patients = patientservice.findAll();
		return new ResponseEntity<List<Patient>>(patients,HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Patient> updatePatient(@RequestBody Patient patient,@PathVariable Integer id) {
		Patient patient2 = patientservice.updateById(patient,id);
		return new ResponseEntity<Patient>(patient2,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePatient(@PathVariable Integer id) {
		patientservice.deletePatient(id);
		return new ResponseEntity<String>("Patient Deleted Successfully...",HttpStatus.FOUND);
	}
	
	

}
