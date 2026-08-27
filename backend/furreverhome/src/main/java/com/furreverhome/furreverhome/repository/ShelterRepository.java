package com.furreverhome.furreverhome.repository;

import com.furreverhome.furreverhome.entities.Shelter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShelterRepository extends JpaRepository<Shelter, Long> {
    Optional<Shelter> findByUserId(Long userId);
}
