import { PencilIcon } from "@heroicons/react/24/solid";
import React from "react";
import { useNavigate } from "react-router-dom";
import { editPet } from '../../service/api/shelterService';
import { useFormSubmit } from '../../hooks/useFormSubmit';
import { useFormFields } from '../../hooks/useFormFields';
import { useImageDataUrl } from '../../hooks/useImageDataUrl';
import FormDialog from '../Form/FormDialog';
import PetFormFields from './PetFormFields';

const UpdatePetDetails = ({ pets, sid, setChange }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const navigate = useNavigate();
    const { readImage } = useImageDataUrl();

    const { submit } = useFormSubmit((data) => editPet(pets.petID, data), {
        successMessage: "Pet Updated!",
        onSuccess: () => {
            navigate(0)
            setChange(true)
            handleOpen();
        },
        onError: () => handleOpen(),
    });

    const { formData, handleChange, setField } = useFormFields({
        type: pets.type,
        breed: pets.breed,
        colour: pets.colour,
        gender: pets.gender,
        birthdate: pets.birthdate,
        petMedicalHistory: pets.petMedicalHistory,
        petImage: pets.petImage,
        shelter: sid,
        adopted: pets.adopted
    });

    const handleImage = (image) => readImage(image, (dataUrl) => setField("petImage", dataUrl));

    const handleSubmit = (event) => {
        event.preventDefault();
        submit(formData);
    }

    return (
        <>
            <button type="button" onClick={handleOpen}><PencilIcon className="h-4 w-4" /></button>
            <FormDialog
                title="Edit Pet Details"
                open={open}
                onOpenChange={handleOpen}
                onSubmit={handleSubmit}
            >
                <PetFormFields formData={formData} handleChange={handleChange} handleImage={handleImage} medicalHistoryPlaceholder="Enter Medical History" />
            </FormDialog>
        </>
    );
}

export default UpdatePetDetails
