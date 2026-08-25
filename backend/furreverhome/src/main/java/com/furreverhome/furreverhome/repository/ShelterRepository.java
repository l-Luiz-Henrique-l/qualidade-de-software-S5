package com.furreverhome.furreverhome.repository;

import com.furreverhome.furreverhome.entities.PetAdopter;
import com.furreverhome.furreverhome.entities.Shelter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ShelterRepository extends JpaRepository<Shelter, Long> {
    Optional<Shelter> findByUserId(Long userId);
}
