import {
    Tab,
    TabPanel,
    Tabs,
    TabsBody,
    TabsHeader,
} from "@material-tailwind/react";
import React, { useState, useEffect } from "react";
import { readLocalStorage } from '../../utils/helper';

import RegisterLostPet from "./RegisterLostPet";

import LostPetCard from "../Card/LostPetCard";
import { getAllLostPets, getLostPetsByUser } from "../../service/api/lostPetService";


const LostAndFoundHome = () => {
    const [activeTab, setActiveTab] = React.useState("1");
    const userId = readLocalStorage("id")
    const [pets, setPets] = useState([]);
    const [particularPet, setParticularPet] = useState({})
    const [loading, setLoading] = useState(false)
    const [particularloading, setParticularLoading] = useState(false)
    const [change, setChange] = useState(false)


    useEffect(() => {
        getAllLostPets()
            .then((response) => {
                setPets(response.data);
                setLoading(true);
            });

        getLostPetsByUser(userId)
            .then((response) => {
                setParticularPet(response.data.lostPetDtoList);

                setParticularLoading(true);
            });
    }, [change])





    return (
        <Tabs value={activeTab}>
            <TabsHeader
                className="rounded-none border-b border-blue-gray-50 bg-transparent m-10"
                indicatorProps={{
                    className:
                        "bg-transparent border-b-2 border-gray-900 shadow-none rounded-none",
                }}
            >

                <Tab
                    key="1"
                    value="1"
                    onClick={() => setActiveTab("1")}
                    className={activeTab === "1" ? "text-gray-900" : ""}
                >
                    Lost Pets
                </Tab>

                <Tab
                    key="2"
                    value="2"
                    onClick={() => setActiveTab("2")}
                    className={activeTab === "2" ? "text-gray-900" : ""}
                >
                    Your Request
                </Tab>

            </TabsHeader>
            <TabsBody>

                <TabPanel key="1" value="1">
                    <div className="grid gap-10 grid-cols-1 m-5 md:grid-cols-4 p-3 sm:p-8">
                        {
                            loading
                                ?
                                pets.map((pet) => {
                                    return (
                                        <LostPetCard
                                        key={pet.id}
                                        id={pet.id}
                                        className="bg-[#f3faff]"
                                        type={pet.type}
                                        breed={pet.breed}
                                        colour={pet.colour}
                                        gender={pet.gender}
                                        phone={pet.phone}
                                        email={pet.email}
                                        petImage={pet.petImage}
                                        tab = "1"

                                        />)
                                })
                                :
                                <></>
                        }
                    </div>
                </TabPanel>


                <TabPanel key="2" value="2">
                    <RegisterLostPet
                        setChange={setChange}
                    />
                    <div className="grid gap-10 grid-cols-1 m-5 md:grid-cols-4 p-3 sm:p-8">
                        {
                            particularloading
                                ?
                                particularPet.map((pet) => {

                                    return (
                                        <LostPetCard
                                            key={pet.id}
                                            id={pet.id}
                                            className="bg-[#f3faff]"
                                            type={pet.type}
                                            breed={pet.breed}
                                            colour={pet.colour}
                                            gender={pet.gender}
                                            phone={pet.phone}
                                            email={pet.email}
                                            petImage={pet.petImage}
                                            setChange={setChange}

                                        />)
                                })
                                :
                                <></>
                        }
                    </div>
                </TabPanel>

            </TabsBody>
        </Tabs>
    );
}

export default LostAndFoundHome;