import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { TrashIcon } from "@heroicons/react/24/solid";
import {
    Avatar,
    Card,
    CardHeader,
    Chip,
    Input,
    Typography
} from "@material-tailwind/react";
import { DataGrid } from '@mui/x-data-grid';
import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { readLocalStorage } from '../../utils/helper';
import RegisterPet from './RegisterPet';
import UpdatePetDetails from './UpdatePetDetails';
import { deletePet as deletePetRequest } from '../../service/api/shelterService';

const PetsTable = ({ pets,setChange }) => {

    const [search, setSearch] = useState('');

    const sid = readLocalStorage("shelterID")
    const navigate = useNavigate()
    
    const handleChange = (e) => {
        setSearch(e.target.value)
    }



    const deletePet = (id) => {
        deletePetRequest(id)
            .then(response => {
                navigate(0)
            })
            .catch(error => {
                console.log(error);
            })
    }

    const handlePetClick = (petId) => {
        navigate("/shelter/pet", {
            state: {
                id: petId
            }
        })
    }
    const columns = [
        { field: 'petID', headerName: 'PetID', width: 90 },
        {
            field: 'petImage',
            headerName: 'Pet',
            width: 150,
            renderCell: (params) => <Avatar src={params.value} onClick={() => handlePetClick(params.row.petID)} />
        },
        {
            field: 'adopted',
            headerName: 'Status',
            width: 150,
            renderCell: (param) => {
                return (
                    param.value ? <Chip color="green" value="Adopted" /> : <Chip color="cyan" value="Not Adopted" />
                )

            }
        },

        {
            field: 'type',
            headerName: 'Type',
            width: 110,
        },
        {
            field: 'breed',
            headerName: 'Breed',
            width: 110,
        },
        {
            field: 'colour',
            headerName: 'Colour',
            width: 110,
        },
        {
            field: 'gender',
            headerName: 'Gender',
            width: 110,
        },
        {
            field: 'birthdate',
            headerName: 'BirthDate',
            width: 110,
            renderCell:(param)=>{
                return param.value.substring(0,10)
            }
        },
        {
            field: "",
            headerName: 'Action',
            width: 500,
            renderCell: (param) => {
                return (

                    <div className="flex gap-4">
                        <UpdatePetDetails pets={param.row} sid={sid} setChange={setChange} />
                        <button type="button" onClick={() => { deletePet(param.row.petID) }}>
                            <TrashIcon className="h-4 w-4 text-red-600" />
                        </button>
                    </div>

                )

            }
        },
    ];


    return (
        <Card className=" h-[calc(100vh-2rem)]  mx-5 my-2">
            <CardHeader floated={false} shadow={false} className="rounded-none my-4">
                <div className="mb-8 flex items-center justify-between gap-8">
                    <div>
                        <Typography variant="h5" color="blue-gray">
                            Registered Pets
                        </Typography>
                        <Typography color="gray" className="mt-1 font-normal">
                            See information about all pets
                        </Typography>
                    </div>

                    <div className="flex shrink-0 flex-col gap-2 sm:flex-row">
                        <Link to="/chat/shelter">
                            <button type="button" className="btn btn-orange m-5">Chat</button>
                        </Link>

                        <RegisterPet setChange={setChange}/>
                    </div>
                </div>
                <div className="flex flex-col items-center justify-between gap-4 md:flex-row">
                    <div className="w-full md:w-72">
                        <Input
                            label="Search"
                            icon={<MagnifyingGlassIcon className="h-5 w-5" />}
                            value={search}
                            onChange={handleChange}
                        />
                    </div>
                </div>
            </CardHeader>


            <DataGrid
                rows={pets.filter((val) => {

                    return(
                        (val.type.toLowerCase().includes(search) || val.breed.toLowerCase().includes(search) || val.colour.toLowerCase().includes(search) ) && val
                    )
                }
                    )}
                getRowId={(row) => row.petID}
                columns={columns}
                initialState={{
                    pagination: {
                        paginationModel: {
                            pageSize: 10,
                        },
                    },
                }}
                pageSizeOptions={[10]}
                checkboxSelection
                disableRowSelectionOnClick

            />


        </Card>
    );
}

export default PetsTable