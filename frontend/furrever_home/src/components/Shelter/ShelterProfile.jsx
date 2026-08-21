import React from 'react'
import { readLocalStorage } from '../../utils/helper'
import UpdateShelterProfile from "../Shelter/UpdateShelterProfile"
import AddressList from '../Profile/AddressList'

const ShelterProfile = () => {
    const user = JSON.parse(readLocalStorage("User"))
    console.log(user);
    return (
        <div className="bg-gray-100">
            <div className="container mx-auto w-[30rem] py-8">
                {/* <div className="grid grid-cols-4 sm:grid-cols-12 gap-6 px-4"> */}
                <div className="col-span-4 sm:col-span-3">
                    <div className="bg-white shadow rounded-lg p-6">
                        <div className="flex flex-col items-center">
                            <img alt={user.name} src={user.imageBase64} className="w-32 h-32 bg-gray-300 rounded-full mb-4 shrink-0">

                            </img>
                            <h1 className="text-xl font-bold">{user.name}</h1>
                            <p className="text-gray-700">Capacity: {user.capacity}</p>
                            <div className="mt-6 flex flex-wrap gap-4 justify-center">
                                <UpdateShelterProfile shelter={user} />
                            </div>
                        </div>
                        <AddressList user={user} />
                    </div>
                </div>

                {/* </div> */}
            </div>
        </div>
    )
}

export default ShelterProfile