package net.amal.demobdccspringdata.web;

import net.amal.demobdccspringdata.entities.Patient;
import net.amal.demobdccspringdata.repositories.PatientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {

    private final PatientRepository patientRepository;

    public PatientRestController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id : " + id));
    }

    @GetMapping("/search")
    public List<Patient> searchPatients(@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        return patientRepository.findByNameContainsIgnoreCase(keyword);
    }

    @PostMapping
    public Patient savePatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id : " + id));
        existingPatient.setName(patient.getName());
        existingPatient.setDateNaissance(patient.getDateNaissance());
        existingPatient.setMalade(patient.isMalade());
        existingPatient.setScore(patient.getScore());
        return patientRepository.save(existingPatient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
    }
}
