import React from 'react'
import { useLocation } from 'react-router-dom'
import PetDetail from './PetDetail'
import ShelterDetail from './ShelterDetail'
import { getPetById } from '../../service/api/shelterService'
import { usePetShelterDetails } from '../../hooks/usePetShelterDetails'

const PetForShelter = () => {
    const location = useLocation();
    const petId = location.state.id;
    const { pet, shelter, vaccine } = usePetShelterDetails(getPetById, petId);

  return (
    <div className="w-full py-6 space-y-6 bg-gray-100">
      <div className="container mx-auto py-8">
        <div className="grid gap-6 grid-cols-2">
          <PetDetail pet={pet} petId={petId} />
          <ShelterDetail shelter={shelter} vaccine={vaccine}  petId={petId}/>
        </div>
      </div>
    </div>
  )
}

export default PetForShelter
