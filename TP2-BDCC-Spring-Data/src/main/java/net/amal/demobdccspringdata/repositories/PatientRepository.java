package net.amal.demobdccspringdata.repositories;

import net.amal.demobdccspringdata.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByNameContainsIgnoreCase(String keyword);
}
