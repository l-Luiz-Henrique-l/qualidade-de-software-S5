import {
  Card
} from "@material-tailwind/react"
import React, { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { toast } from "react-toastify"
import PetCard from '../components/Card/PetCard'
import ShelterCard from '../components/Card/ShelterCard'
import { readLocalStorage } from '../utils/helper'
import { getPetAdopterProfile, searchShelter, getAllShelters, searchPet } from '../service/api/petAdopterService'

const PetAdopterHome = () => {

  const navigate = useNavigate();
  const [data, setData] = useState([]);
  const [filter, setFilter] = useState("Shelter");
  const [searchQuery, setSearchQuery] = useState("");
  const [type, setType] = useState("city");
  const [userCity, setUserCity] = useState("");
  const id = readLocalStorage("id");

  useEffect(() => {
    getPetAdopterProfile(id)
      .then(response => {
        setSearchQuery(response.data.city)
        setUserCity(response.data.city)
        return response.data.city
      })
      .then((city) => {

        searchShelter({
          city: city
        })
          .then(response => {
            setData(response.data.shelterResponseDtoList)

          })
          .catch(error => {
            toast.error("Cannot load data")
          })
      })
      .catch(error => {
        toast.error("Cannot get User details");
      })

  }, [])


  const handleTypeChange = (event) => {
    setType(event.target.value);
  }

  const handleSearch = (event) => {
    event.preventDefault();

    if (filter === "Shelter") {

      if (type === "All") {

        getAllShelters()
          .then(response => {
            setData(response.data)

          })
          .catch(error => {
            toast.error("Cannot get All Shelters")
          })

      }
      else {

        searchShelter({
          [type]: searchQuery
        })
          .then(response => {
            setData(response.data.shelterResponseDtoList)

          })
          .catch(error => {
            toast.error("Cannot load data")
          })



      }
    }
    else {

      searchPet({
        [type]: searchQuery
      })
        .then(response => {
          setData(response.data.petResponseDtoList)

        })
        .catch(error => {
          toast.error("Cannot load data")
        })


    }
  }

  useEffect(() => {
    if (filter === "Shelter") {

      searchShelter({
        city: userCity
      })
        .then(response => {
          setData(response.data.shelterResponseDtoList)

        })
        .catch(error => {
          toast.error("Cannot load data")
        })

    }
    else {

      searchPet({
        type: "dog"
      })
        .then(response => {
          setData(response.data.petResponseDtoList)

        })
        .catch(error => {
          toast.error("Cannot load data")
        })

    }
  }, [filter])

  const handleFilterChange = (event) => {
    if (event.target.value === "Pet") {
      setType("age")
      setSearchQuery("")
    } else {
      setType("city")
      setSearchQuery("")
    }
    setFilter(event.target.value);
  }

  const handleSearchChange = (event) => {
    setSearchQuery(event.target.value);
  }

  const handleShelterClick = (shelterId, userId,shelter1) => {

    navigate(`/adopter/shelter/${shelterId}`, {
      state: {
        userId: userId,
        shelter: shelter1
      }
    })
  }

  const handlePetClick = (petId) => {
    navigate("/adopter/pet", {
      state: {
        id: petId,
      }
    })
  }

  return (

    <section className='lg:flex'>

      <Card className="lg:h-[calc(100vh-2rem)] sm:w-full  lg:max-w-[20rem] m-2 p-4 bg-primary shadow-xl shadow-white-900/5 ">

        <div className='flex align-middle justify-center mt-2'>
          <form onSubmit={handleSearch} className='flex-col container mx-4'>
            <input className=' rounded-2xl flex m-4' type="text" onChange={handleSearchChange} />
            <select
              className=' rounded-2xl flex mx-4'
              name="filter"
              value={filter}
              onChange={handleFilterChange}>
              <option value="Shelter">Shelter</option>
              <option value="Pet">Pet</option>
            </select>

            {filter === "Shelter" && (
              <select
                className=' rounded-2xl flex m-4'
                name="type"
                onChange={handleTypeChange}>
                <option value="city">City</option>
                <option value="name">Name</option>
                <option value="capacity">Capacity</option>
                <option value="All">All</option>
              </select>
            )}
            {filter === "Pet" && (
              <select
                className=' rounded-2xl flex m-4'
                name="type"
                onChange={handleTypeChange}>
                <option value="age">Age</option>
                <option value="breed">Breed</option>
                <option value="type">Type</option>
                <option value="gender">Gender</option>
                <option value="color">Color</option>
              </select>
            )}
            <button
              type="submit"
              className="btn btn-outline align-middle justify-center flex mx-4 bg-orange-500 hover:bg-orange-800"
            >
              Search
            </button>
          </form>
        </div>

      </Card>
      <div>



        <div className="grid gap-8 grid-cols-1 sm:grid-cols-2 md:grid-cols-3 p-3 sm:p-8">

          {filter === "Shelter" &&
            data
              .map((shelter) => {
                return (
                  <ShelterCard
                    className="bg-[#f3faff]"
                    shelterData={shelter}
                    heading={shelter.name}
                    city={shelter.city}
                    thumbnailSrc={shelter.image}
                    capacity={shelter.capacity}
                    contact={shelter.contact}
                    key={shelter.id}
                    shelterId={shelter.user.id}
                    userId={shelter.id}
                    handleClick={handleShelterClick}
                  />
                )
              })}
          {filter === "Pet" &&
            data.map((pet) => {
              return (
                 
                <PetCard
                  key={pet.petId}
                  className="bg-[#f3faff]"
                  type={pet.type}
                  breed={pet.breed}
                  age={pet.age}
                  thumbnailSrc={pet.petImage}
                  shelterName={pet.shelterName}
                  shelterCity={pet.shelterCity}
                  shelterContact={pet.shelterContact}
                  petId={pet.petId}
                  handleClick={handlePetClick}
                />)
            })
          }
        </div>
      </div>

    </section>
  )
}

export default PetAdopterHome
