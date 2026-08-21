import { readLocalStorage } from '../../utils/helper';
import { registerPet } from '../../service/api/shelterService';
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
    birthdate: "",
    petImage: ""
};

const RegisterPet = ({ setChange }) => {
    const [open, setOpen] = React.useState(false);
    const handleOpen = () => setOpen((cur) => !cur);
    const sid = readLocalStorage("shelterID");
    const { readImage } = useImageDataUrl();

    const { formData, handleChange, reset } = useFormFields({ ...emptyFormData, shelter: sid });

    const { submit } = useFormSubmit(registerPet, {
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

    const handleImage = (image) => readImage(image, setPetImage);

    const handleSubmit = (event) => {
        event.preventDefault();

        const data = {
            type: formData.type,
            breed: formData.breed,
            colour: formData.colour,
            gender: formData.gender,
            birthdate: formData.birthdate,
            shelter: sid,
            petImage: image
        }

        submit(data);
    }

    return (
        <>
            <button type="button" className="btn btn-orange m-5" onClick={handleOpen}>Add new Pet</button>
            <FormDialog
                title="Add New Pet"
                subtitle="Enter details of new pet"
                open={open}
                onOpenChange={handleOpen}
                onSubmit={handleSubmit}
            >
                <FormField id="type" label="Type" value={formData.type} onChange={handleChange} placeholder="Enter Pet Type" />
                <FormField id="breed" label="Breed" value={formData.breed} onChange={handleChange} placeholder="Enter Pet Breed" />
                <FormField id="colour" label="Colour" value={formData.colour} onChange={handleChange} placeholder="Enter Pet Colour" />
                <FormField id="gender" label="Gender" value={formData.gender} onChange={handleChange} placeholder="Enter Pet Gender" />
                <FormField id="birthdate" label="Birth Date" type="date" value={formData.birthdate} onChange={handleChange} />

                <ImageUploadField onImageSelected={handleImage} />
            </FormDialog>
        </>
    );
}

export default RegisterPet
