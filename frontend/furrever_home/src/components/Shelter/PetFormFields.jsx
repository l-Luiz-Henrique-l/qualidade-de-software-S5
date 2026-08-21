import React from "react";
import FormField from '../Form/FormField';
import ImageUploadField from '../Form/ImageUploadField';

/**
 * The set of pet fields (Type/Status/Breed/Medical History/Colour/Gender/
 * Birth Date/Image) shared identically by `UpdatePetDetails` and
 * `UpdatePetIndividualDetails` — the only two things that differed between
 * them were the Medical History placeholder text and, of course, the
 * surrounding component logic (which stays in each file).
 */
const PetFormFields = ({ formData, handleChange, handleImage, medicalHistoryPlaceholder = "Enter Medical History" }) => (
    <>
        <FormField id="type" label="Type" value={formData.type} onChange={handleChange} placeholder="Enter Pet Type" />

        <div>
            <label htmlFor="adopted" className="text-sm font-medium leading-6 text-gray-900 flex">
                Status
            </label>
            <div className="mt-1">
                <select name="adopted" id="adopted" value={formData.adopted} onChange={handleChange}>
                    <option value="true">Adopted</option>
                    <option value="false">Not Adopted</option>
                </select>
            </div>
        </div>

        <FormField id="breed" label="Breed" value={formData.breed} onChange={handleChange} placeholder="Enter Pet Breed" />
        <FormField id="petMedicalHistory" label="Medical History" value={formData.petMedicalHistory} onChange={handleChange} placeholder={medicalHistoryPlaceholder} size="40" />
        <FormField id="colour" label="Colour" value={formData.colour} onChange={handleChange} placeholder="Enter Pet Colour" />
        <FormField id="gender" label="Gender" value={formData.gender} onChange={handleChange} placeholder="Enter Pet Gender" />
        <FormField id="birthdate" label="Birth Date" type="date" value={formData.birthdate} onChange={handleChange} />

        <ImageUploadField onImageSelected={handleImage} />
    </>
);

export default PetFormFields;
