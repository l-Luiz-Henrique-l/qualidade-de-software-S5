import React, { useEffect, useState } from 'react'
import { readLocalStorage } from '../../utils/helper'
import { toast } from 'react-toastify'
import UpdatePetIndividualDetails from '../Shelter/UpdatePetIndividualDetails'
import { adoptionRequestExists, adoptPetRequest } from '../../service/api/petAdopterService'
import { useNavigate } from 'react-router-dom'



const PetDetail = ({
  pet,
  petId
}) => {

  const role = readLocalStorage("role")
  const userId = readLocalStorage("petadopterID")
  const [reqExist,setReqExist] = useState(false)
  const sid = readLocalStorage("shelterID")

  const navigate = useNavigate()


  useEffect(()=> {
    if (role === "PETADOPTER") {
      adoptionRequestExists(petId, userId)
      .then(response => {
        setReqExist(true)
      })
      .catch(error => {
        console.log(error)
      })
    }
  },[])

  const handleAdoptionRequest = () => {
    adoptPetRequest({
      petID : petId,
      petAdopterID : userId
    })
    .then(response => {
      setReqExist(true)
      toast.success("Adoption request sent")
    })
    .catch(error => {
      console.log(error)
      toast.error("Cannot send request, Please Try again later")
    })
  }

  const getPetAdoptionRequests=() => {
    navigate("/shelter/pet/petadoptionrequest",{
      state:{
        id:petId,
      }
    })
  }

  const renderActionArea = () => {
    if (pet.adopted) {
      return <p className="flex items-center fonr-bold text-red-500 gap-1">This pet is already adopted</p>;
    }

    if (role === "PETADOPTER") {
      if (reqExist) {
        return <p className="flex items-center fonr-bold text-green-500 gap-1">You have sent request for this pet </p>;
      }
      return <button type="button" onClick={handleAdoptionRequest} className="btn btn-orange mx-auto lg:h-10 sm:h-15">Adopt</button>;
    }

    return (
      <>
        <div className="flex justify-center">
          <span className="text-lg font-normal py-2 mr-3">Want to edit Pet details ? </span>
          <UpdatePetIndividualDetails pets={pet} sid={sid} />
        </div>
        <div className="flex justify-center">
          <button type="button" onClick={getPetAdoptionRequests} className="btn btn-orange mx-auto lg:h-10 sm:h-15">See Pet Adoption Requests</button>
        </div>
      </>
    );
  };

  return (
        <div className="bg-white w- relative group overflow-hidden rounded-lg shadow-lg hover:shadow-xl transition-transform duration-300 ease-in-out hover:-translate-y-2">
            <img
              alt="Rusty"
              className="w-[50%] cursor-pointer transition duration-200 ease-in-out transform hover:scale-110 h-auto mx-auto"
              src={pet.petImage}
            />
            <div className="p-4 dark:bg-gray-950">

            <h2 className="text-2xl font-bold">Type : {pet.type}</h2>
            <div className="grid gap-2 text-lg font-normal py-2">
              <p className="flex items-center gap-1">Birth date : {pet.birthdate}</p>
              <p className="flex items-center gap-1">Gender : {pet.gender}</p>
              <p className="flex items-center gap-1">Breed : {pet.breed}</p>
              <p className="flex items-center gap-1">Medical History : {pet.petMedicalHistory == null ? "none" : pet.petMedicalHistory}</p>
              <p className="flex items-center gap-1">Color : {pet.colour}</p>          
            </div>
            <div>

            {renderActionArea()}

            </div>
              
            </div>
        </div>
  )
}


export default PetDetail
