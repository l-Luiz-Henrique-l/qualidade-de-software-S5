import { PencilIcon } from "@heroicons/react/24/solid";
import React, { useEffect } from "react";
import { editPet } from '../../service/api/shelterService';
import { useFormSubmit } from '../../hooks/useFormSubmit';
import { useFormFields } from '../../hooks/useFormFields';
import { useImageDataUrl } from '../../hooks/useImageDataUrl';
import FormDialog from '../Form/FormDialog';
import PetFormFields from './PetFormFields';

const buildFormData = (pets, sid) => ({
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

const UpdatePetIndividualDetails = ({ pets, sid }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const { readImage } = useImageDataUrl();

    const { submit } = useFormSubmit((data) => editPet(pets.petID, data), {
        successMessage: "Pet Updated!",
        onSuccess: () => handleOpen(),
        onError: () => handleOpen(),
    });

    const { formData, setFormData, handleChange, setField } = useFormFields(buildFormData(pets, sid));

    useEffect(() => {
        setFormData(buildFormData(pets, sid));
        // eslint-disable-next-line react-hooks/exhaustive-deps
    }, [pets]);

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
                <PetFormFields formData={formData} handleChange={handleChange} handleImage={handleImage} medicalHistoryPlaceholder="Enter Pet Medical History" />
            </FormDialog>
        </>
    );
}

export default UpdatePetIndividualDetails
