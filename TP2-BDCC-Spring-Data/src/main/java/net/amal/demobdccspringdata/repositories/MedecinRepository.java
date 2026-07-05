package net.amal.demobdccspringdata.repositories;

import net.amal.demobdccspringdata.entities.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {
    List<Medecin> findByNameContainsIgnoreCase(String keyword);
}
