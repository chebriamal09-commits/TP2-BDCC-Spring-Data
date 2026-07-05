package net.amal.demobdccspringdata.repositories;

import net.amal.demobdccspringdata.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    AppUser findByUsername(String username);
}
