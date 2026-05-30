
package com.tss.repositories;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

import com.tss.entities.Patient;
/**
 *
 * @author pawel
 */
public interface PatientRepository extends CrudRepository<Patient, Long> {
    
    @Override
    List<Patient> findAll();
}
