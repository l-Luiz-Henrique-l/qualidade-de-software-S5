package com.furreverhome.furreverhome.services.adminservices.impl;

import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.entities.User;
import com.furreverhome.furreverhome.repository.ShelterRepository;
import com.furreverhome.furreverhome.repository.UserRepository;
import com.furreverhome.furreverhome.services.adminservices.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final ShelterRepository shelterRepository;
    private final UserRepository userRepository;

    /**
     * Changes the verified status of a user associated with the given email.
     * If the status is "Approve", sets the associated shelter's accepted flag to true and rejected flag to false.
     * If the status is not "Approve", sets the associated shelter's rejected flag to true and accepted flag to false.
     *
     * @param email The email of the user whose verified status needs to be changed.
     * @param status The status to set ("Approve" or not).
     * @return true if the verified status is successfully changed, false otherwise.
     */
    @Override
    public boolean changeVerifiedStatus(String email, String status) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            Optional<Shelter> optionalShelter = shelterRepository.findByUserId(user.getId());
            if (optionalShelter.isPresent()) {
                Shelter shelter = optionalShelter.get();
                if(Objects.equals(status, "Approve")) {
                    shelter.setAccepted(Boolean.TRUE);
                    shelter.setRejected(Boolean.FALSE);
                } else{
                    shelter.setRejected(Boolean.TRUE);
                    shelter.setAccepted(Boolean.FALSE);
                }
                shelterRepository.save(shelter);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }
}
