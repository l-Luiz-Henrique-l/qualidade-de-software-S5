package com.furreverhome.furreverhome.repository;

import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.Shelter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByShelter(Shelter shelter);
}
