package com.furreverhome.furreverhome.repository;

import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.PetVaccination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PetVaccinationRepository extends JpaRepository<PetVaccination, Long> {

    List<PetVaccination> findByPet(Pet pet);
    boolean existsByPetAndVaccineName(Pet pet, String vaccineName);

    Optional<PetVaccination> findFirstByPetAndDateGreaterThanOrderByDateAsc(Pet pet, LocalDate today);

}
