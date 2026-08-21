import React from "react";
import { useNavigate } from "react-router-dom";
import { deleteLocalStorage, readLocalStorage, saveLocalStorage } from '../../utils/helper';
import { updateShelterProfile } from '../../service/api/shelterService';
import { useFormSubmit } from '../../hooks/useFormSubmit';
import { useFormFields } from '../../hooks/useFormFields';
import { useImageDataUrl } from '../../hooks/useImageDataUrl';
import FormField from '../Form/FormField';
import ImageUploadField from '../Form/ImageUploadField';
import FormDialog from '../Form/FormDialog';

const UpdateShelterProfile = ({ shelter }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const navigate = useNavigate();
    const id = readLocalStorage("shelterID");
    const userId = readLocalStorage("id")
    const { readImage } = useImageDataUrl();

    const blankFormData = {
        name: "",
        address: "",
        capacity: "",
        city: "",
        country: "",
        zipcode: "",
        contact: "",
        shelter: id
    };

    const { formData, handleChange, setField, reset } = useFormFields({
        name: shelter.name,
        address: shelter.address,
        capacity: shelter.capacity,
        city: shelter.city,
        country: shelter.country,
        zipcode: shelter.zipcode,
        contact: shelter.contact,
        imageBase64: "",
        shelter: id
    });

    const { submit } = useFormSubmit((data) => updateShelterProfile(userId, data), {
        successMessage: "Successfully Updated Shelter info",
        onSuccess: (res) => {
            deleteLocalStorage("User")
            saveLocalStorage("User", JSON.stringify(res.data))
            navigate(0)
            handleOpen();
            reset(blankFormData);
        },
        onError: () => {
            handleOpen();
            reset(blankFormData);
        },
    });

    const handleImage = (image) => readImage(image, (dataUrl) => setField("imageBase64", dataUrl));

    const handleSubmit = (event) => {
        event.preventDefault();
        submit(formData);
    }

    return (
        <>
            <button type="button" className="btn btn-orange m-5 " onClick={handleOpen}>Update Profile</button>
            <FormDialog
                title="Update Profile"
                open={open}
                onOpenChange={handleOpen}
                onSubmit={handleSubmit}
                submitLabel="Update"
            >
                <FormField id="name" label="Name" value={formData.name} onChange={handleChange} placeholder="Enter Last name" />
                <FormField id="phoneNumber" label="Phone number" value={formData.contact} onChange={handleChange} placeholder="Enter Phone number" />
                <FormField id="address" label="Address" value={formData.address} onChange={handleChange} placeholder="Enter Address" />
                <FormField id="city" label="City" value={formData.city} onChange={handleChange} placeholder="Enter City" />
                <FormField id="country" label="Country" value={formData.country} onChange={handleChange} placeholder="Enter country" />
                <FormField id="zipcode" label="Zip Code" value={formData.zipcode} onChange={handleChange} placeholder="Enter Zipcode" />

                <ImageUploadField onImageSelected={handleImage} />
            </FormDialog>
        </>
    );
}

export default UpdateShelterProfile
