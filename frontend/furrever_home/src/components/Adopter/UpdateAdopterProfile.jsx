import React, { useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { deleteLocalStorage, readLocalStorage, saveLocalStorage } from '../../utils/helper';
import { updateAdopterProfile } from '../../service/api/userService';
import { useFormSubmit } from '../../hooks/useFormSubmit';
import { useFormFields } from '../../hooks/useFormFields';
import FormField from '../Form/FormField';
import FormDialog from '../Form/FormDialog';

const buildFormData = (user) => ({
    firstName: user.firstName,
    lastName: user.lastName,
    phoneNumber: user.phoneNumber,
    address: user.address,
    city: user.city,
    country: user.country,
    zipcode: user.zipcode
});

const UpdateAdopterProfile = ({ user }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const navigate = useNavigate();
    const userId = readLocalStorage("id")

    const { submit } = useFormSubmit((data) => updateAdopterProfile(userId, data), {
        successMessage: "Successfully Updated User info",
        onSuccess: (res) => {
            deleteLocalStorage("User")
            saveLocalStorage("User", JSON.stringify(res.data))
            navigate(0)
            handleOpen();
        },
        onError: () => handleOpen(),
    });

    const { formData, setFormData, handleChange } = useFormFields(buildFormData(user));

    useEffect(() => {
        setFormData(buildFormData(user));
        // eslint-disable-next-line react-hooks/exhaustive-deps
    }, [user]);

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
                <FormField id="firstName" label="First Name" value={formData.firstName} onChange={handleChange} placeholder="Enter First Name" />
                <FormField id="lastName" label="Last Name" value={formData.lastName} onChange={handleChange} placeholder="Enter Last name" />
                <FormField id="phoneNumber" label="Phone number" value={formData.phoneNumber} onChange={handleChange} placeholder="Enter Phone number" />
                <FormField id="address" label="Address" value={formData.address} onChange={handleChange} placeholder="Enter Address" />
                <FormField id="city" label="City" value={formData.city} onChange={handleChange} placeholder="Enter City" />
                <FormField id="country" label="Country" value={formData.country} onChange={handleChange} placeholder="Enter country" />
                <FormField id="zipcode" label="Zip Code" value={formData.zipcode} onChange={handleChange} placeholder="Enter Zipcode" />
            </FormDialog>
        </>
    );
}

export default UpdateAdopterProfile
