
package com.tss.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tss.entities.Patient;
import com.tss.repositories.PatientRepository;

import java.util.List;
/**
 *
 * @author pawel
 */
@RestController
@RequestMapping("/api/patients")
public class PatientRestController {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @GetMapping
    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }
    
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient){
        return patientRepository.save(patient);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient input){
        return patientRepository.findById(id)
                .map(patient -> {
                    patient.setName(input.getName());
                    patient.setSurname(input.getSurname());
                    patient.setIllnessDescription(input.getIllnessDescription());
                    return new ResponseEntity<>(patientRepository.save(patient), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id){
        if (patientRepository.existsById(id)){
            patientRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
