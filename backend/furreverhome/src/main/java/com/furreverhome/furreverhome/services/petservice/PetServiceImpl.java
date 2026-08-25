package com.furreverhome.furreverhome.services.petservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.Pet.PetDto;
import com.furreverhome.furreverhome.dto.Pet.PetMapper;
import com.furreverhome.furreverhome.dto.Pet.PetVaccineDto;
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
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Pet lookup and vaccination management.
 * <p>
 * {@code Pet -> PetDto} mapping used to be duplicated here (a private
 * {@code mapPetToDto} that repeated every field already mapped by
 * {@link PetMapper#toDto(Pet)}, just to additionally attach the vaccine
 * name list). It now reuses {@link PetMapper#toDto(Pet, List)}.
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
     *
     * @param petID The ID of the pet to retrieve information for.
     * @return A PetDto object containing the information of the pet.
     * @throws RuntimeException if the pet with the given ID is not found.
     */
    public PetDto getPetInfo(Long petID) {
        Optional<Pet> optionalPet = petRepository.findById(petID);
        if (optionalPet.isPresent()) {
            Pet pet = optionalPet.get();
            List<String> vaccineNameList = petVaccinationRepository.findByPet(pet).stream()
                    .map(PetVaccination::getVaccineName)
                    .collect(Collectors.toList());
            return petMapper.toDto(pet, vaccineNameList);
        } else {
            throw new RuntimeException("Pet not found.");
        }
    }

    /**
     * Adds vaccination details for a pet.
     *
     * @param petVaccineDto The vaccination details to be added.
     * @param petID         The ID of the pet to add vaccination details for.
     * @return A GenericResponse indicating the result of the operation.
     * @throws RuntimeException if the pet with the given ID is not found.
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
            throw new RuntimeException("Pet with petID " + petID + " not found.");
        }
    }

    /**
     * Updates the pet vaccination notification information based on the next vaccination date.
     * If a pet vaccination is found with a date greater than today's date, it updates the next vaccination
     * date in the PetVaccinationInfo entity.
     *
     * @param pet The pet for which vaccination notification information is to be updated.
     */
    private void updatePetVaccinationNotificationInfo(Pet pet) {
        Date today = new Date();
        Optional<PetVaccination> petVaccination = petVaccinationRepository.findFirstByPetAndDateGreaterThanOrderByDateAsc(pet, today);

        if (petVaccination.isPresent()) {
            PetVaccination nextVaccination = petVaccination.get();
            PetVaccinationInfo petVaccinationInfo = petVaccinationInfoRepository.findById(pet.getPetID())
                    .orElse(new PetVaccinationInfo()); // Create a new one if not found

            petVaccinationInfo.setPetID(pet.getPetID());
           
//            petVaccinationInfo.setPet(pet); // This correctly links the PetVaccinationInfo to the Pet.
            LocalDate nextVaccinationDate = nextVaccination.getDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            petVaccinationInfo.setLastVaccinationDate(petVaccinationInfo.getLastVaccinationDate());
            petVaccinationInfo.setNextVaccinationDate(nextVaccinationDate);
            petVaccinationInfoRepository.save(petVaccinationInfo);
        }
    }

}
