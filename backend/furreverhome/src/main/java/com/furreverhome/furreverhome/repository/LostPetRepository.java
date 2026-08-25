package com.furreverhome.furreverhome.repository;

import com.furreverhome.furreverhome.entities.LostPet;
import com.furreverhome.furreverhome.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LostPetRepository extends JpaRepository<LostPet, Long> {
    List<LostPet> findByUser(User user);
}
