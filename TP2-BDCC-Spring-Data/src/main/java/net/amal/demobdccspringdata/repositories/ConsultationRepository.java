package net.amal.demobdccspringdata.repositories;

import net.amal.demobdccspringdata.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
}
