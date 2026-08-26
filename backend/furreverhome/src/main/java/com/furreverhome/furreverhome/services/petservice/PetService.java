package com.furreverhome.furreverhome.services.petservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetDto;
import com.furreverhome.furreverhome.dto.pet.PetVaccineDto;

public interface PetService {

    PetDto getPetInfo(Long petID);

    GenericResponse addVaccinationDetails(PetVaccineDto petVaccineDto, Long petID);
}
