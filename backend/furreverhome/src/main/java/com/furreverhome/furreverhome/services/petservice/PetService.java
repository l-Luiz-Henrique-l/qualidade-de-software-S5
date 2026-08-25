package com.furreverhome.furreverhome.services.petservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.Pet.PetDto;
import com.furreverhome.furreverhome.dto.Pet.PetVaccineDto;

public interface PetService {

    PetDto getPetInfo(Long petID);

    GenericResponse addVaccinationDetails(PetVaccineDto petVaccineDto, Long petID);
}
