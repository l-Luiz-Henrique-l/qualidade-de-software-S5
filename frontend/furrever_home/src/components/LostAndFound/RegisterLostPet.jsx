import React from "react";
import { registerLostPet } from "../../service/api/lostPetService";
import { useFormSubmit } from '../../hooks/useFormSubmit';
import { useFormFields } from '../../hooks/useFormFields';
import { useImageDataUrl } from '../../hooks/useImageDataUrl';
import FormField from '../Form/FormField';
import ImageUploadField from '../Form/ImageUploadField';
import FormDialog from '../Form/FormDialog';

const emptyFormData = {
    type: "",
    breed: "",
    colour: "",
    gender: "",
    phone: "",
    email: "",
    petImage: ""
};

const RegisterLostPet = ({ setChange }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const { readImage } = useImageDataUrl();

    const { formData, handleChange, setField, reset } = useFormFields(emptyFormData);

    const { submit } = useFormSubmit(registerLostPet, {
        successMessage: "New Pet added!",
        onSuccess: () => {
            setChange(true)
            handleOpen();
            reset();
        },
        onError: () => {
            handleOpen();
            reset();
        },
    });

    const handleImage = (image) => readImage(image, (dataUrl) => setField("petImage", dataUrl));

    const handleSubmit = (event) => {
        event.preventDefault();
        submit(formData);
    }

    return (
        <>
            <button type="button" className="btn btn-orange m-5" onClick={handleOpen}>Add new Pet</button>
            <FormDialog
                title="Register Lost Pet"
                subtitle="Enter details of new pet"
                open={open}
                onOpenChange={handleOpen}
                onSubmit={handleSubmit}
            >
                <FormField id="type" label="Type" value={formData.type} onChange={handleChange} placeholder="Enter Pet Type" />
                <FormField id="breed" label="Breed" value={formData.breed} onChange={handleChange} placeholder="Enter Pet Breed" />
                <FormField id="colour" label="Colour" value={formData.colour} onChange={handleChange} placeholder="Enter Pet Colour" />
                <FormField id="gender" label="Gender" value={formData.gender} onChange={handleChange} placeholder="Enter Pet Gender" />
                <FormField id="email" label="Email address" type="email" autoComplete="email" value={formData.email} onChange={handleChange} placeholder="Your Email Address" />
                <FormField id="phone" label="Phone Number" type="tel" autoComplete="tel" value={formData.phone} onChange={handleChange} placeholder="Your Phone Number" />

                <ImageUploadField onImageSelected={handleImage} />
            </FormDialog>
        </>
    );
}

export default RegisterLostPet
