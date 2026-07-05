package net.amal.demobdccspringdata;

import net.amal.demobdccspringdata.entities.*;
import net.amal.demobdccspringdata.enums.StatusRDV;
import net.amal.demobdccspringdata.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
public class Tp2BdccSpringDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp2BdccSpringDataApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository,
                            PatientRepository patientRepository,
                            MedecinRepository medecinRepository,
                            RendezVousRepository rendezVousRepository,
                            ConsultationRepository consultationRepository,
                            AppUserRepository appUserRepository,
                            AppRoleRepository appRoleRepository) {
        return args -> {
            productRepository.save(Product.builder().name("Computer").price(3400).quantity(2).build());
            productRepository.save(Product.builder().name("Printer").price(1200).quantity(13).build());
            productRepository.save(Product.builder().name("Smart Phone").price(1300).quantity(4).build());

            productRepository.findAll().forEach(System.out::println);

            Patient patient1 = patientRepository.save(Patient.builder()
                    .name("Amal Chebri")
                    .dateNaissance(new Date())
                    .malade(false)
                    .score(20)
                    .build());

            Patient patient2 = patientRepository.save(Patient.builder()
                    .name("Sara Alami")
                    .dateNaissance(new Date())
                    .malade(true)
                    .score(35)
                    .build());

            Medecin medecin1 = medecinRepository.save(Medecin.builder()
                    .name("Dr Ahmed")
                    .email("ahmed@gmail.com")
                    .specialite("Cardiologie")
                    .build());

            Medecin medecin2 = medecinRepository.save(Medecin.builder()
                    .name("Dr Fatima")
                    .email("fatima@gmail.com")
                    .specialite("Dentiste")
                    .build());

            RendezVous rendezVous = rendezVousRepository.save(RendezVous.builder()
                    .date(new Date())
                    .status(StatusRDV.PENDING)
                    .patient(patient1)
                    .medecin(medecin1)
                    .build());

            consultationRepository.save(Consultation.builder()
                    .dateConsultation(new Date())
                    .rapport("Consultation normale")
                    .rendezVous(rendezVous)
                    .build());

            AppRole roleAdmin = appRoleRepository.save(AppRole.builder().roleName("ADMIN").build());
            AppRole roleUser = appRoleRepository.save(AppRole.builder().roleName("USER").build());

            appUserRepository.save(AppUser.builder()
                    .username("admin")
                    .password("1234")
                    .roles(List.of(roleAdmin, roleUser))
                    .build());

            appUserRepository.save(AppUser.builder()
                    .username("user")
                    .password("1234")
                    .roles(List.of(roleUser))
                    .build());
        };
    }
}
