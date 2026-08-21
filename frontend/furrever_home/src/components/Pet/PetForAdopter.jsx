import React from 'react'
import { useLocation } from 'react-router-dom'
import PetDetail from './PetDetail'
import ShelterDetail from './ShelterDetail'
import { getPetInfo } from '../../service/api/petAdopterService'
import { usePetShelterDetails } from '../../hooks/usePetShelterDetails'

const PetForAdopter = () => {
  const location = useLocation();
  const petId = location.state.id;
  const { pet, shelter, vaccine } = usePetShelterDetails(getPetInfo, petId);

  return (
    <div className="w-full py-6 space-y-6 bg-gray-100">
      <div className="container mx-auto py-8">
        <div className="grid gap-6 grid-cols-3 mx-auto" >
            <PetDetail pet={pet} petId={petId} />
            <ShelterDetail shelter={shelter} vaccine={vaccine} petId={petId}/>     
        </div>
      </div>
    </div>
  )
}

export default PetForAdopter
