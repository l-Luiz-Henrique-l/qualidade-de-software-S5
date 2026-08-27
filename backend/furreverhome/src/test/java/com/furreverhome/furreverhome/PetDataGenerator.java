package com.furreverhome.furreverhome;

import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.PetVaccinationInfo;
import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.entities.User;

import java.time.LocalDate;

public class PetDataGenerator {

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private PetDataGenerator() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Creates a mock PetVaccinationInfo object with the provided parameters.
     *
     * @param petId               The ID of the pet.
     * @param type                The type of the pet.
     * @param breed               The breed of the pet.
     * @param lastVaccinationDate The date of the last vaccination.
     * @param nextVaccinationDate The date of the next vaccination.
     * @return A PetVaccinationInfo object with mock data.
     */
    public static PetVaccinationInfo createMockPetVaccinationInfo(Long petId, String type, String breed, LocalDate lastVaccinationDate, LocalDate nextVaccinationDate) {
        Pet pet = new Pet();
        pet.setPetID(petId);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setColour("Black");
        pet.setGender("Male");
        pet.setBirthdate(LocalDate.now());
        pet.setAge(3);
        pet.setAdopted(false);

        Shelter shelter = new Shelter();
        shelter.setUser(new User()); // Assuming User is a class that contains an email field
        shelter.getUser().setEmail("test@example.com"); // Ensure this is set
        pet.setShelter(shelter);

        PetVaccinationInfo petVaccinationInfo = new PetVaccinationInfo();
        petVaccinationInfo.setPetID(petId);
        petVaccinationInfo.setPet(pet);
        petVaccinationInfo.setLastVaccinationDate(lastVaccinationDate);
        petVaccinationInfo.setNextVaccinationDate(nextVaccinationDate);

        return petVaccinationInfo;
    }
}