import React, { useEffect, useState } from 'react';
import {
    Card,
    CardHeader,
    Typography,
} from "@material-tailwind/react";
import { DataGrid } from '@mui/x-data-grid';
import { useLocation } from 'react-router-dom'
import { toast } from 'react-toastify'
import { getAdoptionRequests } from '../../service/api/shelterService'

const PetAdoptionRequests = () => {

    const location = useLocation();

    const petId = location.state.id;
    const [adopters,setAdopters] = useState([])


    useEffect(()=>{
        getAdoptionRequests(petId)
        .then(response=>{


            setAdopters(response.data.petAdopters)
        })
        .catch(error=>{
            toast.error("Cannot get Adoption Requests, Please try again later")
            console.log(error)
        })
    },[])

    const columns = [
        { field: 'id', headerName: 'Adopter ID', width: 120 },
        { field: 'firstname', headerName: 'First Name', width: 150 },
        { field: 'lastname', headerName: 'Last Name', width: 150 },
        { field: 'phone_number', headerName: 'Contact', width: 150 },
        { field: 'address', headerName: 'Address', width: 200 },
        { field: 'city', headerName: 'City', width: 150 },
    ];

    return (
        <Card className="h-[calc(100vh-2rem)] mx-5 my-2">
            <CardHeader floated={false} shadow={false} className="rounded-none my-4">
                <div className="mb-8 flex items-center justify-between gap-8">
                    <div>
                        <Typography variant="h5" color="blue-gray">
                            Pet Adoption Requests
                        </Typography>
                        <Typography color="gray" className="mt-1 font-normal">
                            See information about all adoption requests
                        </Typography>
                    </div>
                </div>
            </CardHeader>

            <DataGrid
                rows={adopters}
                getRowId={(row) => row.id}
                columns={columns}
                pageSize={10}
                disableRowSelectionOnClick
            />
        </Card>
    );
}

export default PetAdoptionRequests;
