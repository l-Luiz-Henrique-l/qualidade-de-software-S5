package com.furreverhome.furreverhome.services.petservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetDto;
import com.furreverhome.furreverhome.dto.pet.PetMapper;
import com.furreverhome.furreverhome.dto.pet.PetVaccineDto;
import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.PetVaccination;
import com.furreverhome.furreverhome.entities.PetVaccinationInfo;
import com.furreverhome.furreverhome.repository.PetRepository;
import com.furreverhome.furreverhome.repository.PetVaccinationInfoRepository;
import com.furreverhome.furreverhome.repository.PetVaccinationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Pet lookup and vaccination management.
 */
@Service
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final PetVaccinationRepository petVaccinationRepository;
    private final PetVaccinationInfoRepository petVaccinationInfoRepository;
    private final PetMapper petMapper;

    /**
     * Retrieves the information of a pet by its ID.
     */
    public PetDto getPetInfo(Long petID) {
        Optional<Pet> optionalPet = petRepository.findById(petID);
        if (optionalPet.isPresent()) {
            Pet pet = optionalPet.get();
            List<String> vaccineNameList = petVaccinationRepository.findByPet(pet).stream()
                    .map(PetVaccination::getVaccineName)
                    .toList();
            return petMapper.toDto(pet, vaccineNameList);
        } else {
            throw new NoSuchElementException("Pet not found.");
        }
    }

    /**
     * Adds vaccination details for a pet.
     */
    public GenericResponse addVaccinationDetails(PetVaccineDto petVaccineDto, Long petID) {
        Optional<Pet> optionalPet = petRepository.findById(petID);
        if (optionalPet.isPresent()) {
            Pet pet = optionalPet.get();
            PetVaccination petVaccination = new PetVaccination();
            if (petVaccinationRepository.existsByPetAndVaccineName(pet, petVaccineDto.getVaccineName())) {
                return new GenericResponse("already present");
            } else {
                petVaccination.setPet(pet);
                petVaccination.setVaccineName(petVaccineDto.getVaccineName());
                petVaccination.setDate(petVaccineDto.getDate());
                petVaccination.setVaccineGiven(petVaccineDto.isVaccineGiven());
                petVaccinationRepository.save(petVaccination);              
                return new GenericResponse("Vaccination added.");
            }
        } else {
            throw new NoSuchElementException("Pet with petID " + petID + " not found.");
        }
    }

    /**
     * Updates the pet vaccination notification information based on the next vaccination date.
     */
    public void updatePetVaccinationNotificationInfo(Pet pet) {
        LocalDate today = LocalDate.now(ZoneId.systemDefault()); // Atualizado para LocalDate
        Optional<PetVaccination> petVaccination = petVaccinationRepository.findFirstByPetAndDateGreaterThanOrderByDateAsc(pet, today);

        if (petVaccination.isPresent()) {
            PetVaccination nextVaccination = petVaccination.get();
            PetVaccinationInfo petVaccinationInfo = petVaccinationInfoRepository.findById(pet.getPetID())
                    .orElse(new PetVaccinationInfo());

            petVaccinationInfo.setPetID(pet.getPetID());
           
            // Como nextVaccination.getDate() já retorna LocalDate, atribuímos diretamente
            LocalDate nextVaccinationDate = nextVaccination.getDate();
            petVaccinationInfo.setLastVaccinationDate(petVaccinationInfo.getLastVaccinationDate());
            petVaccinationInfo.setNextVaccinationDate(nextVaccinationDate);
            petVaccinationInfoRepository.save(petVaccinationInfo);
        }
    }
}